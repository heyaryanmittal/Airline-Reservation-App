package com.airline.service;

import com.airline.dao.AirportDAO;
import com.airline.dao.BookingDAO;
import com.airline.dao.FlightDAO;
import com.airline.model.Airport;
import com.airline.model.Flight;
import com.airline.model.SeatClass;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class FlightService {
    private FlightDAO flightDAO;
    private AirportDAO airportDAO;
    private BookingDAO bookingDAO;

    public FlightService() {
        this.flightDAO = new FlightDAO();
        this.airportDAO = new AirportDAO();
        this.bookingDAO = new BookingDAO();
    }

    public List<Airport> getAllAirports() throws SQLException {
        return airportDAO.getAllAirports();
    }

    public List<Flight> searchFlights(String source, String dest, Date date) throws SQLException {
        return flightDAO.searchFlights(source, dest, date);
    }

    public List<Flight> getAllFlights() throws SQLException {
        return flightDAO.getAllFlights();
    }

    public void addFlight(Flight flight) throws SQLException {
        flightDAO.addFlight(flight);
    }

    public void updateFlight(Flight flight) throws SQLException {
        flightDAO.updateFlight(flight);
    }

    public void deleteFlight(int id) throws SQLException {
        flightDAO.deleteFlight(id);
    }

    public Flight getFlightById(int id) throws SQLException {
        return flightDAO.getFlightById(id);
    }

    // Calculate available seats
    public int getAvailableSeats(int flightId, SeatClass seatClass) throws SQLException {
        Flight flight = flightDAO.getFlightById(flightId);
        if (flight == null)
            return 0;

        int totalCapacity = (seatClass == SeatClass.ECONOMY) ? flight.getEconomySeatsTotal()
                : flight.getBusinessSeatsTotal();
        int booked = bookingDAO.getBookedSeats(flightId, seatClass);

        return Math.max(0, totalCapacity - booked);
    }
}
