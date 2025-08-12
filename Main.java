import dao.PassengerDAO;
//import model.Passenger;
import dao.FlightDAO;
//import model.Flight;
import dao.AircraftDAO;

//import java.sql.SQLException;
//import java.util.List;
import java.util.Scanner;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;

public class Main {
    private static PassengerDAO passengerDAO = new PassengerDAO();
    private static FlightDAO flightDAO = new FlightDAO();
    private static AircraftDAO aircraftDAO = new AircraftDAO();
    private static Scanner scanner = new Scanner(System.in);
   // private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static PassengerService passengerService = new PassengerService(passengerDAO, scanner);
    private static FlightService flightService = new FlightService(flightDAO, aircraftDAO, scanner);
    private static BookingService bookingService = new BookingService(flightDAO, passengerDAO, scanner);
    private static AirportService airportService = new AirportService(flightDAO, bookingService, scanner);
    private static AircraftService aircraftService = new AircraftService(aircraftDAO, scanner);

    public static void main(String[] args) {
        System.out.println(System.getProperty("java.class.path"));
        while (true) {
            System.out.println("\n--- Airline Operations Manager ---");
            System.out.println("1. Passenger Operations");
            System.out.println("2. Flight Operations");
            System.out.println("3. Booking Operations");
            System.out.println("4. Airport Operations");
            System.out.println("5. Aircraft Operations");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int mainChoice = Integer.parseInt(scanner.nextLine());
            switch (mainChoice) {
                case 1:
                    passengerMenu();
                    break;
                case 2:
                    flightMenu();
                    break;
                case 3:
                    bookingMenu();
                    break;
                case 4:
                    airportService.airportMenu();
                    break;
                case 5:
                    aircraftService.menu();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void passengerMenu() {
        while (true) {
            System.out.println("\n--- Passenger Operations ---");
            System.out.println("1. Add Passenger");
            System.out.println("2. View All Passengers");
            System.out.println("3. Update Passenger");
            System.out.println("4. Delete Passenger");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    passengerService.addPassenger();
                    break;
                case 2:
                    passengerService.viewAllPassengers();
                    break;
                case 3:
                    passengerService.updatePassenger();
                    break;
                case 4:
                    passengerService.deletePassenger();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void flightMenu() {
        while (true) {
            System.out.println("\n--- Flight Operations ---");
            System.out.println("1. Add Flight");
            System.out.println("2. View All Flights");
            System.out.println("3. Update Flight");
            System.out.println("4. Delete Flight");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    flightService.addFlight();
                    break;
                case 2:
                    flightService.viewAllFlights();
                    break;
                case 3:
                    flightService.updateFlight();
                    break;
                case 4:
                    flightService.deleteFlight();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void bookingMenu() {
        while (true) {
            System.out.println("\n--- Booking Operations ---");
            System.out.println("1. Book a Flight");
            System.out.println("2. View All Bookings");
            System.out.println("3. View Bookings by Passenger");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    bookingService.bookFlight();
                    break;
                case 2:
                    bookingService.viewAllBookings();
                    break;
                case 3:
                    bookingService.viewBookingsByPassenger();
                    break;
                case 4:
                    bookingService.cancelBooking();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
} 

