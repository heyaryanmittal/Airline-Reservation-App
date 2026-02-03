package com.airline.controller;

import com.airline.model.Airport;
import com.airline.model.Flight;
import com.airline.model.SeatClass;
import com.airline.service.FlightService;

import java.sql.Date;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class FlightController {
    private FlightService flightService;

    public FlightController() {
        this.flightService = new FlightService();
    }

    public List<Airport> getAllAirports() {
        try {
            return flightService.getAllAirports();
        } catch (SQLException e) {
            System.err.println("Error fetching airports: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public List<Flight> searchFlights(String source, String dest, Date date) {
        try {
            return flightService.searchFlights(source, dest, date);
        } catch (SQLException e) {
            System.err.println("Error searching flights: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public List<Flight> getAllFlights() {
        try {
            return flightService.getAllFlights();
        } catch (SQLException e) {
            System.err.println("Error fetching flights: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public void addFlight(Flight flight) {
        try {
            flightService.addFlight(flight);
            System.out.println("Flight added successfully.");
        } catch (SQLException e) {
            System.err.println("Error adding flight: " + e.getMessage());
        }
    }

    public void updateFlight(Flight flight) {
        try {
            flightService.updateFlight(flight);
            System.out.println("Flight updated.");
        } catch (SQLException e) {
            System.err.println("Error updating flight: " + e.getMessage());
        }
    }

    public void deleteFlight(int id) {
        try {
            flightService.deleteFlight(id);
            System.out.println("Flight deleted.");
        } catch (SQLException e) {
            System.err.println("Error deleting flight: " + e.getMessage());
        }
    }

    public Flight getFlightById(int id) {
        try {
            return flightService.getFlightById(id);
        } catch (SQLException e) {
            System.err.println("Error fetching flight: " + e.getMessage());
            return null;
        }
    }

    public int getAvailableSeats(int flightId, SeatClass seatClass) {
        try {
            return flightService.getAvailableSeats(flightId, seatClass);
        } catch (SQLException e) {
            System.err.println("Error calculating seats: " + e.getMessage());
            return 0;
        }
    }
}
