package com.airline.dao;

import com.airline.config.DBConnection;
import com.airline.model.Airport;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AirportDAO {

    public List<Airport> getAllAirports() throws SQLException {
        List<Airport> airports = new ArrayList<>();
        String sql = "SELECT * FROM airports ORDER BY city";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                airports.add(new Airport(
                        rs.getString("code"),
                        rs.getString("name"),
                        rs.getString("city"),
                        rs.getString("country")));
            }
        }
        return airports;
    }

    public Airport getAirportByCode(String code) throws SQLException {
        String sql = "SELECT * FROM airports WHERE code = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, code);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Airport(
                            rs.getString("code"),
                            rs.getString("name"),
                            rs.getString("city"),
                            rs.getString("country"));
                }
            }
        }
        return null;
    }
}
