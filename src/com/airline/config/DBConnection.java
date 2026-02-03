package com.airline.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static String url = "jdbc:mysql://localhost:3306/airline_reservation?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static String user = "";
    private static String password = "";

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (java.io.InputStream input = new java.io.FileInputStream("db.properties")) {
            java.util.Properties prop = new java.util.Properties();
            prop.load(input);

            if (prop.getProperty("db.url") != null)
                url = prop.getProperty("db.url");
            if (prop.getProperty("db.user") != null)
                user = prop.getProperty("db.user");
            if (prop.getProperty("db.password") != null)
                password = prop.getProperty("db.password");

            System.out.println("Loaded config from db.properties");
        } catch (java.io.IOException ex) {
            System.out.println("Using default localhost config.");
        }
    }

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found", e);
        }
    }
}
