# Airline Reservation System
Command to run the program:

java -cp "out;lib/mysql-connector-j-8.3.0.jar" com.airline.Main

A complete Console-based Airline Reservation System built with Java (JDBC) and MySQL.

## Features
- **User Authentication**: Registration and Login for Customers and Admins.
- **Flight Management**: Search, viewing details, and Admin management (Add/Update/Delete).
- **Booking System**: Transactional booking with seat availability checks and payment simulation.
- **Reporting**: View bookings and flight status.

## Architecture
- **Layered Architecture**: UI -> Controller -> Service -> DAO -> Database.
- **Technology**: Java (JDK 20+), JDBC, MySQL 8.
- **Design Patterns**: DAO Pattern, Singleton (DBConnection), MVC-like separation.

## Setup Instructions

### 1. Database Setup
1. Ensure MySQL 8 is installed and running.
2. Execute the SQL scripts in `database/` folder:
   - Run `database/schema.sql` to create the database and tables.
   - Run `database/seed_data.sql` to populate initial data.

### 2. Configuration
1. Open `src/com/airline/config/DBConnection.java`.
2. Update the `USER` and `PASSWORD` constants to match your MySQL installation.

### 3. Dependencies
- You need the **MySQL Connector/J** library (JAR file).
- Download it from: [https://dev.mysql.com/downloads/connector/j/](https://dev.mysql.com/downloads/connector/j/)

### 4. Compilation and Execution

#### Windows (Command Prompt/PowerShell)
Assumes `javac` and `java` are in your PATH and the MySQL Connector JAR is in a `lib` folder (create one if needed) or referenced by path.

**Step 1: Create a generic output folder**
```powershell
mkdir out
```

**Step 2: Compile**
Replace `path/to/mysql-connector-j-8.x.x.jar` with the actual path to your downloaded JAR.
```powershell
javac -d out -cp ".;path/to/mysql-connector-j-8.x.x.jar" src/com/airline/Main.java src/com/airline/*/*.java
```
*Note: You may need to recursively include all java files or list them.*

Easier compile command (if all sources are under src):
```powershell
dir -Recurse *.java | % { $_.FullName } > sources.txt
javac -d out -cp ".;path/to/mysql-connector-j-8.x.x.jar" @sources.txt
del sources.txt
```

**Step 3: Run**
```powershell
java -cp "out;path/to/mysql-connector-j-8.x.x.jar" com.airline.Main
```

## Admin Credentials (from seed data)
- **Username**: `admin`
- **Password**: `admin123`

## Customer Credentials (from seed data)
- **Username**: `john_doe`
- **Password**: `pass123`
