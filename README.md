# Airline Operations Manager

A comprehensive Java-based airline management system that handles passengers, flights, bookings, aircraft, and airports with PDF ticket generation capabilities.

## 📋 Table of Contents
- [Project Overview](#project-overview)
- [Features](#features)
- [System Architecture](#system-architecture)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Database Setup](#database-setup)
- [Project Structure](#project-structure)
- [Usage Guide](#usage-guide)
- [API Reference](#api-reference)
- [Troubleshooting](#troubleshooting)
- [Technical Notes](#technical-notes)

## 🎯 Project Overview

The Airline Operations Manager is a console-based application that simulates real airline operations. It provides a comprehensive solution for managing:
- **Passenger Management**: Add, view, update, and delete passenger records
- **Flight Operations**: Schedule flights, manage routes, and track seat availability
- **Booking System**: Book flights, generate PDF tickets with QR codes, and manage reservations
- **Aircraft Management**: Track aircraft inventory and assign them to flights
- **Airport Operations**: Manage airport-specific operations and flight bookings

## ✨ Features

### Core Functionality
- **Passenger Management**
  - Add new passengers with contact information
  - View all passengers or search by ID
  - Update passenger details
  - Delete passenger records

- **Flight Management**
  - Create new flights with origin, destination, and timing
  - View all flights with detailed information
  - Update flight details
  - Delete flights
  - Track seat availability (Business/Economy)

- **Booking System**
  - Book flights for passengers
  - Choose between Business and Economy class
  - Automatic seat count management
  - Generate professional PDF tickets with QR codes
  - View and cancel bookings

- **Aircraft Management**
  - Add new aircraft with specifications
  - View aircraft inventory
  - Update aircraft details
  - Delete aircraft records

- **Airport Operations**
  - Book flights from specific airports
  - Handle departure and arrival operations

### Technical Features
- **PDF Generation**: Professional flight tickets with company branding
- **QR Code Integration**: Encoded ticket information for easy verification
- **Database Integration**: MySQL database for persistent data storage
- **Object-Oriented Design**: Clean, maintainable code structure
- **Error Handling**: Comprehensive exception handling and user feedback

## 🏗️ System Architecture

### Design Pattern
- **MVC (Model-View-Controller)** architecture
- **DAO (Data Access Object)** pattern for database operations
- **Service Layer** for business logic
- **Console-based UI** for user interaction

### Technology Stack
- **Language**: Java 8+
- **Database**: MySQL
- **PDF Generation**: Apache PDFBox 2.0.29
- **QR Code**: ZXing 3.5.2
- **Database Driver**: MySQL Connector/J 9.3.0
- **Build Tool**: Manual compilation with classpath

## 📋 Prerequisites

### Required Software
- **Java Development Kit (JDK) 8 or higher**
- **MySQL Server 5.7 or higher**
- **Command Line Interface** (PowerShell/Command Prompt)

### Required Libraries (JAR files)
- `pdfbox-2.0.29.jar` - PDF generation
- `fontbox-2.0.29.jar` - Font handling for PDFs
- `commons-logging-1.2.jar` - Logging support
- `mysql-connector-j-9.3.0.jar` - MySQL database connection
- `zxing-core-3.5.2.jar` - QR code generation core
- `zxing-javase-3.5.2.jar` - QR code image generation

## 🚀 Installation & Setup

### Step 1: Download Required Libraries
```bash
# Download PDFBox and related libraries
# Download ZXing libraries
# Download MySQL Connector
```

### Step 2: Project Setup
1. **Clone or download** the project to your local machine
2. **Place all JAR files** in the project root directory
3. **Ensure Java is installed** and accessible from command line
4. **Set up MySQL database** (see Database Setup section)

### Step 3: Database Configuration
Edit `util/DBConnection.java` with your MySQL credentials:
```java
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```

## 🗄️ Database Setup

### 1. Create Database
```sql
CREATE DATABASE airline_ops;
USE airline_ops;
```

### 2. Run SQL Script
Execute the `airline_ops_tables.sql` file to create all required tables:
```bash
mysql -u your_username -p airline_ops < airline_ops_tables.sql
```

### 3. Database Schema
The system creates the following tables:
- **passengers**: Passenger information (ID, name, email, phone)
- **flights**: Flight details (ID, number, origin, destination, timing, seats)
- **bookings**: Booking records (ID, passenger_id, flight_id, date, class)
- **aircraft**: Aircraft inventory (ID, model, capacity, status)
- **airports**: Airport information (ID, code, name, city)

## 📁 Project Structure

```
AirlineOpsManager/
├── Main.java                          # Main application entry point
├── model/                             # Data models/entities
│   ├── Passenger.java                 # Passenger entity
│   ├── Flight.java                    # Flight entity
│   ├── Booking.java                   # Booking entity
│   └── Aircraft.java                  # Aircraft entity
├── dao/                               # Data Access Objects
│   ├── PassengerDAO.java              # Passenger database operations
│   ├── FlightDAO.java                 # Flight database operations
│   ├── BookingDAO.java                # Booking database operations
│   └── AircraftDAO.java               # Aircraft database operations
├── service/                           # Business logic services
│   ├── PassengerService.java          # Passenger management logic
│   ├── FlightService.java             # Flight management logic
│   ├── BookingService.java            # Booking and ticket generation
│   ├── AircraftService.java           # Aircraft management logic
│   └── AirportService.java            # Airport-specific operations
├── util/                              # Utility classes
│   └── DBConnection.java              # Database connection management
├── run.bat                            # Windows batch file for easy execution
├── airline_ops_tables.sql             # Database schema and sample data
└── JAR files/                         # Required external libraries
```

## 🎮 Usage Guide

### Quick Start
1. **Double-click `run.bat`** (Windows) or run `.\run.ps1` (PowerShell)
2. **Select an option** from the main menu
3. **Follow the prompts** to perform operations

### Manual Execution
```bash
# Compile all Java files
javac -cp ".;pdfbox-2.0.29.jar;fontbox-2.0.29.jar;commons-logging-1.2.jar;mysql-connector-j-9.3.0.jar;zxing-core-3.5.2.jar;zxing-javase-3.5.2.jar" *.java

# Run the application
java -cp ".;pdfbox-2.0.29.jar;fontbox-2.0.29.jar;commons-logging-1.2.jar;mysql-connector-j-9.3.0.jar;zxing-core-3.5.2.jar;zxing-javase-3.5.2.jar" Main
```

### Main Menu Options

#### 1. Passenger Operations
- **Add Passenger**: Create new passenger records
- **View All Passengers**: Display all registered passengers
- **View Passenger by ID**: Search for specific passenger
- **Update Passenger**: Modify existing passenger information
- **Delete Passenger**: Remove passenger records

#### 2. Flight Operations
- **Add Flight**: Create new flight schedules
- **View All Flights**: Display all scheduled flights
- **View Flight by ID**: Search for specific flight
- **Update Flight**: Modify flight details
- **Delete Flight**: Remove flight schedules

#### 3. Booking Operations
- **Book Flight**: Reserve seats on flights
- **View All Bookings**: Display all reservations
- **View Bookings by Passenger**: Check passenger's booking history
- **Cancel Booking**: Cancel existing reservations

#### 4. Airport Operations
- **Book Flight from Airport**: Handle airport-specific bookings
- **View Airport Operations**: Manage airport-related tasks

#### 5. Aircraft Operations
- **Add Aircraft**: Register new aircraft
- **View All Aircraft**: Display aircraft inventory
- **Update Aircraft**: Modify aircraft specifications
- **Delete Aircraft**: Remove aircraft records

## 🔧 API Reference

### Key Classes and Methods

#### PassengerService
```java
public void addPassenger()           // Add new passenger
public void viewAllPassengers()      // Display all passengers
public void viewPassengerById()      // Search passenger by ID
public void updatePassenger()        // Update passenger details
public void deletePassenger()        // Remove passenger
```

#### FlightService
```java
public void addFlight()              // Create new flight
public void viewAllFlights()         // Display all flights
public void viewFlightById()         // Search flight by ID
public void updateFlight()           // Update flight details
public void deleteFlight()           // Remove flight
```

#### BookingService
```java
public void bookFlight()             // Book a flight
public void viewAllBookings()        // Display all bookings
public void viewBookingsByPassenger() // View passenger's bookings
public void cancelBooking()          // Cancel a booking
public static void generateTicketPDF() // Generate PDF ticket
```

#### AircraftService
```java
public void addAircraft()            // Register new aircraft
public void viewAllAircraft()        // Display aircraft inventory
public void updateAircraft()         // Update aircraft details
public void deleteAircraft()         // Remove aircraft
```

## 🚨 Troubleshooting

### Common Issues and Solutions

#### 1. "No suitable driver found" Error
**Problem**: MySQL JDBC driver not loaded
**Solution**: Ensure `mysql-connector-j-9.3.0.jar` is in classpath

#### 2. "Standard14Fonts cannot be resolved" Error
**Problem**: PDFBox font import issue
**Solution**: Use `PDType1Font.HELVETICA_BOLD` instead of `Standard14Fonts.FontName.HELVETICA_BOLD`

#### 3. "ClassNotFoundException: Main" Error
**Problem**: Classes not compiled
**Solution**: Run `javac` command first, then `java`

#### 4. Database Connection Failed
**Problem**: MySQL connection issues
**Solution**: 
- Check MySQL service is running
- Verify credentials in `DBConnection.java`
- Ensure database `airline_ops` exists

#### 5. PDF Generation Fails
**Problem**: PDFBox library issues
**Solution**: Ensure all PDFBox JAR files are in classpath

### Error Messages Reference
- **"Error retrieving flights"**: Database connection or query issue
- **"No flight available"**: No flights match search criteria
- **"No seats left"**: Flight is fully booked
- **"Passenger not found"**: Invalid passenger ID
- **"Invalid flight ID"**: Flight doesn't exist

## 📝 Technical Notes

### Database Design
- **Normalized structure** to prevent data redundancy
- **Foreign key relationships** between tables
- **Auto-incrementing primary keys** for unique identification

### PDF Generation Process
1. **Create PDDocument** with A4 page
2. **Set up content stream** for drawing
3. **Draw borders and headers** with company branding
4. **Create data table** with passenger and flight information
5. **Generate QR code** with encoded ticket data
6. **Save PDF** to local filesystem

### QR Code Content
The QR code contains all ticket information:
- Passenger details (name, email, phone)
- Flight information (number, aircraft, route, timing)
- Booking details (class, ID, date)

### Memory Management
- **Proper resource cleanup** in PDF generation
- **Connection pooling** for database operations
- **Exception handling** to prevent resource leaks

### Performance Considerations
- **Efficient database queries** with proper indexing
- **Batch operations** for multiple records
- **Stream processing** for large datasets

## 🔄 Future Enhancements

### Potential Improvements
- **Web-based interface** using Spring Boot
- **REST API** for external integrations
- **Email notifications** for booking confirmations
- **Payment processing** integration
- **Real-time flight tracking**
- **Mobile application** support
- **Advanced reporting** and analytics
- **Multi-language support**

### Code Refactoring Opportunities
- **Eliminate duplicate code** in booking methods
- **Implement dependency injection**
- **Add unit tests** for better code quality
- **Use configuration files** for database settings
- **Implement logging framework**

## 📞 Support and Maintenance

### Development Notes
- **Last Updated**: Current session
- **Java Version**: 8+
- **Database**: MySQL 5.7+
- **Dependencies**: See Prerequisites section

### Maintenance Tasks
- **Regular database backups**
- **JAR file updates** for security patches
- **Code review** for optimization opportunities
- **User feedback** collection and implementation

---

**Note**: This system is designed for educational and demonstration purposes. For production use, implement proper security measures, input validation, and error logging.
