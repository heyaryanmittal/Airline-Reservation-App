package com.airline.dao;

import com.airline.config.DBConnection;
import com.airline.model.Flight;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {

    public List<Flight> searchFlights(String sourceCode, String destCode, Date travelDate) throws SQLException {
        List<Flight> flights = new ArrayList<>();
        // Note: Using DATE(departure_time) to compare only the date part
        String sql = "SELECT * FROM flights WHERE source_code = ? AND destination_code = ? AND DATE(departure_time) = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sourceCode);
            stmt.setString(2, destCode);
            stmt.setDate(3, travelDate);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    flights.add(mapFlight(rs));
                }
            }
        }
        return flights;
    }

    public Flight getFlightById(int id) throws SQLException {
        String sql = "SELECT * FROM flights WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapFlight(rs);
                }
            }
        }
        return null;
    }

    public void addFlight(Flight flight) throws SQLException {
        String sql = "INSERT INTO flights (flight_number, source_code, destination_code, departure_time, arrival_time, economy_seats_total, business_seats_total, price_economy, price_business) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, flight.getFlightNumber());
            stmt.setString(2, flight.getSourceCode());
            stmt.setString(3, flight.getDestinationCode());
            stmt.setTimestamp(4, flight.getDepartureTime());
            stmt.setTimestamp(5, flight.getArrivalTime());
            stmt.setInt(6, flight.getEconomySeatsTotal());
            stmt.setInt(7, flight.getBusinessSeatsTotal());
            stmt.setBigDecimal(8, flight.getPriceEconomy());
            stmt.setBigDecimal(9, flight.getPriceBusiness());

            stmt.executeUpdate();
        }
    }

    public void updateFlight(Flight flight) throws SQLException {
        String sql = "UPDATE flights SET price_economy = ?, price_business = ?, economy_seats_total = ?, business_seats_total = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBigDecimal(1, flight.getPriceEconomy());
            stmt.setBigDecimal(2, flight.getPriceBusiness());
            stmt.setInt(3, flight.getEconomySeatsTotal());
            stmt.setInt(4, flight.getBusinessSeatsTotal());
            stmt.setInt(5, flight.getId());

            stmt.executeUpdate();
        }
    }

    public void deleteFlight(int id) throws SQLException {
        String sql = "DELETE FROM flights WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Helper to map result set to Flight object
    private Flight mapFlight(ResultSet rs) throws SQLException {
        return new Flight(
                rs.getInt("id"),
                rs.getString("flight_number"),
                rs.getString("source_code"),
                rs.getString("destination_code"),
                rs.getTimestamp("departure_time"),
                rs.getTimestamp("arrival_time"),
                rs.getInt("economy_seats_total"),
                rs.getInt("business_seats_total"),
                rs.getBigDecimal("price_economy"),
                rs.getBigDecimal("price_business"));
    }

    public List<Flight> getAllFlights() throws SQLException {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flights ORDER BY departure_time";

        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                flights.add(mapFlight(rs));
            }
        }
        return flights;
    }
}
