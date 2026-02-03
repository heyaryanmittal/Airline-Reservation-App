USE airline_reservation;

-- Insert Admins and Users
-- Passwords are plain text for this demo as requested (simple JDBC)
INSERT INTO users (username, password, email, role) VALUES 
('admin', 'admin123', 'admin@airline.com', 'ADMIN'),
('john_doe', 'pass123', 'john@gmail.com', 'CUSTOMER'),
('jane_smith', 'pass123', 'jane@yahoo.com', 'CUSTOMER');

-- Insert Airports
INSERT INTO airports (code, name, city, country) VALUES
('JFK', 'John F. Kennedy International Airport', 'New York', 'USA'),
('LHR', 'Heathrow Airport', 'London', 'UK'),
('DXB', 'Dubai International Airport', 'Dubai', 'UAE'),
('SIN', 'Changi Airport', 'Singapore', 'Singapore'),
('HND', 'Haneda Airport', 'Tokyo', 'Japan');

-- Insert Flights
-- Dates are purposefully generic or future dates relative to typical demo time
INSERT INTO flights (flight_number, source_code, destination_code, departure_time, arrival_time, economy_seats_total, business_seats_total, price_economy, price_business) VALUES
('AI-101', 'JFK', 'LHR', '2025-12-01 10:00:00', '2025-12-01 22:00:00', 150, 20, 500.00, 1200.00),
('AI-102', 'LHR', 'DXB', '2025-12-02 14:00:00', '2025-12-03 00:00:00', 180, 30, 400.00, 900.00),
('AI-103', 'DXB', 'SIN', '2025-12-03 08:00:00', '2025-12-03 20:00:00', 200, 40, 450.00, 1100.00),
('AI-104', 'SIN', 'HND', '2025-12-04 09:30:00', '2025-12-04 17:30:00', 160, 25, 600.00, 1300.00),
('AI-105', 'HND', 'JFK', '2025-12-05 11:00:00', '2025-12-05 23:00:00', 140, 20, 700.00, 1500.00);
