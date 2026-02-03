package com.airline.controller;

import com.airline.model.Booking;
import com.airline.model.Payment;
import com.airline.service.BookingService;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class BookingController {
    private BookingService bookingService;

    public BookingController() {
        this.bookingService = new BookingService();
    }

    public boolean createBooking(Booking booking, Payment payment) {
        try {
            bookingService.createBooking(booking, payment);
            System.out.println("Booking successful! Booking ID: " + booking.getId());
            return true;
        } catch (SQLException e) {
            System.err.println("Error creating booking: " + e.getMessage());
            return false;
        }
    }

    public List<Booking> getUserBookings(int userId) {
        try {
            return bookingService.getUserBookings(userId);
        } catch (SQLException e) {
            System.err.println("Error fetching user bookings: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public List<Booking> getAllBookings() {
        try {
            return bookingService.getAllBookings();
        } catch (SQLException e) {
            System.err.println("Error fetching all bookings: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public void cancelBooking(int bookingId) {
        try {
            bookingService.cancelBooking(bookingId);
            System.out.println("Booking cancelled successfully.");
        } catch (SQLException e) {
            System.err.println("Error cancelling booking: " + e.getMessage());
        }
    }
}
