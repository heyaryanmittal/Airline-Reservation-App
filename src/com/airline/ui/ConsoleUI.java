package com.airline.ui;

import com.airline.controller.BookingController;
import com.airline.controller.FlightController;
import com.airline.controller.UserController;
import com.airline.model.*;
import com.airline.util.InputUtil;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

public class ConsoleUI {
    private UserController userController;
    private FlightController flightController;
    private BookingController bookingController;
    private User currentUser;

    public ConsoleUI() {
        this.userController = new UserController();
        this.flightController = new FlightController();
        this.bookingController = new BookingController();
    }

    public void start() {
        System.out.println("Welcome to Airline Reservation System");
        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else if (currentUser.getRole() == Role.ADMIN) {
                showAdminMenu();
            } else {
                showCustomerMenu();
            }
        }
    }

    private void showMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");

        int choice = InputUtil.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void login() {
        String username = InputUtil.readString("Username: ");
        String password = InputUtil.readString("Password: ");
        currentUser = userController.login(username, password);
        if (currentUser != null) {
            System.out.println("Login successful! Welcome, " + currentUser.getUsername());
        }
    }

    private void register() {
        String username = InputUtil.readString("Choose Username: ");
        String password = InputUtil.readString("Choose Password: ");
        String email = InputUtil.readString("Email: ");
        // Ideally prompt for role or default to customer. For demo, we let them pick
        // (or default to Customer).
        // Let's simple ask "Are you an admin? (y/n)" - actually better to just default
        // to CUSTOMER for public reg.
        Role role = Role.CUSTOMER;

        User user = userController.dataRegister(username, password, email, role);
        if (user != null) {
            System.out.println("Registration successful. Please login.");
        }
    }

    private void showCustomerMenu() {
        System.out.println("\n--- Customer Menu ---");
        System.out.println("1. Search & Book Flights");
        System.out.println("2. View My Bookings");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Logout");

        int choice = InputUtil.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                searchAndBook();
                break;
            case 2:
                viewMyBookings();
                break;
            case 3:
                cancelBooking();
                break;
            case 4:
                logout();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void showAdminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. View All Flights");
        System.out.println("2. Add Flight");
        System.out.println("3. Update Flight");
        System.out.println("4. Delete Flight");
        System.out.println("5. View All Bookings");
        System.out.println("6. Logout");

        int choice = InputUtil.readInt("Enter choice: ");
        switch (choice) {
            case 1:
                viewAllFlights();
                break;
            case 2:
                addFlight();
                break;
            case 3:
                updateFlight();
                break;
            case 4:
                deleteFlight();
                break;
            case 5:
                viewAllBookings();
                break;
            case 6:
                logout();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void logout() {
        currentUser = null;
        System.out.println("Logged out.");
    }

    private void searchAndBook() {
        System.out.println("\n--- Search Flights ---");
        // List airports for convenience
        List<Airport> airports = flightController.getAllAirports();
        System.out.println("Available Airports: ");
        for (Airport a : airports) {
            System.out.print(a.getCode() + " ");
        }
        System.out.println();

        String source = InputUtil.readString("From (Code): ");
        String dest = InputUtil.readString("To (Code): ");
        Date date = InputUtil.readDate("Date of Travel");

        List<Flight> flights = flightController.searchFlights(source, dest, date);
        if (flights.isEmpty()) {
            System.out.println("No flights found for this route and date.");
            return;
        }

        System.out.println("\nAvailable Flights:");
        for (Flight f : flights) {
            System.out.println("ID: " + f.getId() + " | " + f.getFlightNumber() + " | Dep: " + f.getDepartureTime()
                    + " | Arr: " + f.getArrivalTime());
            System.out.println("   Economy: $" + f.getPriceEconomy() + " | Business: $" + f.getPriceBusiness());
        }

        int flightId = InputUtil.readInt("Enter Flight ID to book (or 0 to cancel): ");
        if (flightId == 0)
            return;

        Flight selectedFlight = null;
        for (Flight f : flights) {
            if (f.getId() == flightId) {
                selectedFlight = f;
                break;
            }
        }

        if (selectedFlight == null) {
            System.out.println("Invalid Flight ID.");
            return;
        }

        bookFlight(selectedFlight, date);
    }

    private void bookFlight(Flight flight, Date travelDate) {
        System.out.println("Select Class: 1. Economy (" + flight.getPriceEconomy() + "), 2. Business ("
                + flight.getPriceBusiness() + ")");
        int classChoice = InputUtil.readInt("Choice: ");
        SeatClass seatClass = (classChoice == 2) ? SeatClass.BUSINESS : SeatClass.ECONOMY;
        BigDecimal pricePerSeat = (seatClass == SeatClass.BUSINESS) ? flight.getPriceBusiness()
                : flight.getPriceEconomy();

        // Check availability
        int available = flightController.getAvailableSeats(flight.getId(), seatClass);
        System.out.println("Available " + seatClass + " seats: " + available);
        if (available == 0) {
            System.out.println("Sorry, no seats available in this class.");
            return;
        }

        int seats = InputUtil.readInt("Number of seats: ");
        if (seats > available) {
            System.out.println("Not enough seats available.");
            return;
        }

        BigDecimal totalPrice = pricePerSeat.multiply(new BigDecimal(seats));
        System.out.println("Total Price: $" + totalPrice);
        String confirm = InputUtil.readString("Confirm booking? (y/n): ");
        if (!confirm.equalsIgnoreCase("y"))
            return;

        // Payment Simulation
        System.out.println("\n--- Payment ---");
        String method = InputUtil.readString("Enter Payment Method (Card/UPI): ");

        Booking booking = new Booking();
        booking.setUserId(currentUser.getId());
        booking.setFlightId(flight.getId());
        booking.setTravelDate(travelDate);
        booking.setSeatClass(seatClass);
        booking.setSeatCount(seats);
        booking.setTotalPrice(totalPrice);

        Payment payment = new Payment();
        payment.setAmount(totalPrice);
        payment.setPaymentMethod(method);

        bookingController.createBooking(booking, payment);
    }

    private void viewMyBookings() {
        System.out.println("\n--- My Bookings ---");
        List<Booking> bookings = bookingController.getUserBookings(currentUser.getId());
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }

    private void cancelBooking() {
        viewMyBookings();
        int bId = InputUtil.readInt("Enter Booking ID to cancel (0 to go back): ");
        if (bId == 0)
            return;
        bookingController.cancelBooking(bId);
    }

    // Admin Methods

    private void viewAllFlights() {
        List<Flight> flights = flightController.getAllFlights();
        for (Flight f : flights) {
            System.out.println(f);
        }
    }

    private void addFlight() {
        System.out.println("\n--- Add Flight ---");
        String fNum = InputUtil.readString("Flight Number: ");
        String src = InputUtil.readString("Source Code: ");
        String dest = InputUtil.readString("Dest Code: ");
        Timestamp dep = InputUtil.readDateTime("Departure");
        Timestamp arr = InputUtil.readDateTime("Arrival");
        int ecoSeats = InputUtil.readInt("Economy Capacity: ");
        int busSeats = InputUtil.readInt("Business Capacity: ");
        double ecoPrice = InputUtil.readDouble("Economy Price: ");
        double busPrice = InputUtil.readDouble("Business Price: ");

        Flight f = new Flight();
        f.setFlightNumber(fNum);
        f.setSourceCode(src);
        f.setDestinationCode(dest);
        f.setDepartureTime(dep);
        f.setArrivalTime(arr);
        f.setEconomySeatsTotal(ecoSeats);
        f.setBusinessSeatsTotal(busSeats);
        f.setPriceEconomy(BigDecimal.valueOf(ecoPrice));
        f.setPriceBusiness(BigDecimal.valueOf(busPrice));

        flightController.addFlight(f);
    }

    private void updateFlight() {
        int id = InputUtil.readInt("Enter Flight ID to update: ");
        Flight f = flightController.getFlightById(id);
        if (f == null) {
            System.out.println("Flight not found.");
            return;
        }

        System.out.println("Updating Flight " + f.getFlightNumber());
        double ecoPrice = InputUtil.readDouble("New Economy Price: ");
        double busPrice = InputUtil.readDouble("New Business Price: ");
        int ecoSeats = InputUtil.readInt("New Economy Capacity: ");
        int busSeats = InputUtil.readInt("New Business Capacity: ");

        f.setPriceEconomy(BigDecimal.valueOf(ecoPrice));
        f.setPriceBusiness(BigDecimal.valueOf(busPrice));
        f.setEconomySeatsTotal(ecoSeats);
        f.setBusinessSeatsTotal(busSeats);

        flightController.updateFlight(f);
    }

    private void deleteFlight() {
        int id = InputUtil.readInt("Enter Flight ID to delete: ");
        String confirm = InputUtil.readString("Are you sure? (y/n): ");
        if (confirm.equalsIgnoreCase("y")) {
            flightController.deleteFlight(id);
        }
    }

    private void viewAllBookings() {
        List<Booking> bookings = bookingController.getAllBookings();
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }
}
