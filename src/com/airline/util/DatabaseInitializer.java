package com.airline.util;

import com.airline.config.DBConnection;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void main(String[] args) {
        System.out.println("Initializing Database on Cloud...");

        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement()) {

            System.out.println("Connected to: " + conn.getMetaData().getURL());

            runScript(stmt, "database/cloud_schema.sql");
            runScript(stmt, "database/cloud_seed_data.sql");

            System.out.println("Database Initialization Complete!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void runScript(Statement stmt, String filePath) throws IOException {
        System.out.println("Running script: " + filePath);
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Remove comments
                if (line.trim().startsWith("--"))
                    continue;

                sb.append(line).append(" ");

                // Execute statement on semicolon
                if (line.trim().endsWith(";")) {
                    String sql = sb.toString().trim();
                    if (!sql.isEmpty()) {
                        try {
                            stmt.execute(sql);
                        } catch (Exception e) {
                            System.out.println("Error running statement: " + sql);
                            System.out.println("Message: " + e.getMessage());
                        }
                    }
                    sb.setLength(0); // Reset buffer
                }
            }
        }
    }
}
