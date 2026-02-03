package com.airline.service;

import com.airline.dao.BookingDAO;
import com.airline.model.Booking;
import com.airline.model.Payment;
import java.sql.SQLException;
import java.util.List;

public class BookingService {
    private BookingDAO bookingDAO;
    private FlightService flightService; // To check availability

    public BookingService() {
        this.bookingDAO = new BookingDAO();
        this.flightService = new FlightService();
    }

    public void createBooking(Booking booking, Payment payment) throws SQLException {
        // 1. Check Availability
        int available = flightService.getAvailableSeats(booking.getFlightId(), booking.getSeatClass());
        if (available < booking.getSeatCount()) {
            throw new SQLException(
                    "Not enough seats available. Requested: " + booking.getSeatCount() + ", Available: " + available);
        }

        // 2. Delegate to DAO for transaction
        bookingDAO.createBookingWithPayment(booking, payment);
    }

    public List<Booking> getUserBookings(int userId) throws SQLException {
        return bookingDAO.getBookingsByUserId(userId);
    }

    public List<Booking> getAllBookings() throws SQLException {
        return bookingDAO.getAllBookings();
    }

    public void cancelBooking(int bookingId) throws SQLException {
        // In a real system, we might check if cancellation is allowed (e.g. 24h before)
        bookingDAO.cancelBooking(bookingId);
    }
}
