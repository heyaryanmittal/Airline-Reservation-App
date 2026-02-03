package com.airline.dao;

import com.airline.config.DBConnection;
import com.airline.model.Booking;
import com.airline.model.BookingStatus;
import com.airline.model.Payment;
import com.airline.model.SeatClass;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // Returns total seats booked for a flight and class
    public int getBookedSeats(int flightId, SeatClass seatClass) throws SQLException {
        String sql = "SELECT SUM(seat_count) FROM bookings WHERE flight_id = ? AND seat_class = ? AND status != 'CANCELLED'";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, flightId);
            stmt.setString(2, seatClass.name());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    public void createBookingWithPayment(Booking booking, Payment payment) throws SQLException {
        Connection conn = null;
        PreparedStatement bookingStmt = null;
        PreparedStatement paymentStmt = null;
        PreparedStatement updateBookingStmt = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start Transaction

            // 1. Insert Booking as PENDING
            String bookingSql = "INSERT INTO bookings (user_id, flight_id, travel_date, seat_class, seat_count, total_price, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            bookingStmt = conn.prepareStatement(bookingSql, Statement.RETURN_GENERATED_KEYS);
            bookingStmt.setInt(1, booking.getUserId());
            bookingStmt.setInt(2, booking.getFlightId());
            bookingStmt.setDate(3, booking.getTravelDate());
            bookingStmt.setString(4, booking.getSeatClass().name());
            bookingStmt.setInt(5, booking.getSeatCount());
            bookingStmt.setBigDecimal(6, booking.getTotalPrice());
            bookingStmt.setString(7, BookingStatus.PENDING.name());

            bookingStmt.executeUpdate();

            int bookingId = -1;
            try (ResultSet generatedKeys = bookingStmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    bookingId = generatedKeys.getInt(1);
                    booking.setId(bookingId);
                } else {
                    throw new SQLException("Creating booking failed, no ID obtained.");
                }
            }

            // 2. Insert Payment
            String paymentSql = "INSERT INTO payments (booking_id, amount, payment_method, status) VALUES (?, ?, ?, ?)";
            paymentStmt = conn.prepareStatement(paymentSql);
            paymentStmt.setInt(1, bookingId);
            paymentStmt.setBigDecimal(2, payment.getAmount()); // Should match booking price
            paymentStmt.setString(3, payment.getPaymentMethod());
            paymentStmt.setString(4, "SUCCESS"); // Simulating success

            paymentStmt.executeUpdate();

            // 3. Update Booking to CONFIRMED
            String updateSql = "UPDATE bookings SET status = ? WHERE id = ?";
            updateBookingStmt = conn.prepareStatement(updateSql);
            updateBookingStmt.setString(1, BookingStatus.CONFIRMED.name());
            updateBookingStmt.setInt(2, bookingId);
            updateBookingStmt.executeUpdate();

            conn.commit(); // Commit Transaction

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (updateBookingStmt != null)
                updateBookingStmt.close();
            if (paymentStmt != null)
                paymentStmt.close();
            if (bookingStmt != null)
                bookingStmt.close();
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    public List<Booking> getBookingsByUserId(int userId) throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id = ? ORDER BY booking_date DESC";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    bookings.add(mapBooking(rs));
                }
            }
        }
        return bookings;
    }

    public List<Booking> getAllBookings() throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings ORDER BY booking_date DESC";
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                bookings.add(mapBooking(rs));
            }
        }
        return bookings;
    }

    public void cancelBooking(int bookingId) throws SQLException {
        String sql = "UPDATE bookings SET status = 'CANCELLED' WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            stmt.executeUpdate();
        }
    }

    private Booking mapBooking(ResultSet rs) throws SQLException {
        return new Booking(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getInt("flight_id"),
                rs.getTimestamp("booking_date"),
                rs.getDate("travel_date"),
                SeatClass.valueOf(rs.getString("seat_class")),
                rs.getInt("seat_count"),
                rs.getBigDecimal("total_price"),
                BookingStatus.valueOf(rs.getString("status")));
    }
}
