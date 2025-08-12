import dao.FlightDAO;
import model.Flight;
import java.util.List;
import java.util.Scanner;

public class AirportService {
    private final FlightDAO flightDAO;
    private final BookingService bookingService;
    private final Scanner scanner;

    public AirportService(FlightDAO flightDAO, BookingService bookingService, Scanner scanner) {
        this.flightDAO = flightDAO;
        this.bookingService = bookingService;
        this.scanner = scanner;
    }

    public void airportMenu() {
        System.out.print("Enter airport name: ");
        String airport = scanner.nextLine();
        while (true) {
            System.out.println("\n--- Airport Operations for '" + airport + "' ---");
            System.out.println("1. Show Arrivals");
            System.out.println("2. Show Departures");
            System.out.println("3. Book a Flight");
            System.out.println("4. Back");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    showArrivals(airport);
                    break;
                case 2:
                    showDepartures(airport);
                    break;
                case 3:
                    bookFromAirport(airport);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void showArrivals(String airport) {
        try {
            List<Flight> arrivals = flightDAO.getAllFlights();
            arrivals.removeIf(f -> !f.getDestination().equalsIgnoreCase(airport));
            if (arrivals.isEmpty()) {
                System.out.println("No arrivals at this airport.");
            } else {
                System.out.println("Arrivals at " + airport + ":");
                System.out.printf("%-8s %-10s %-12s %-17s %-17s\n", "FlightID", "Number", "From", "Departure", "Arrival");
                System.out.println("--------------------------------------------------------------------------");
                for (Flight f : arrivals) {
                    System.out.printf("%-8d %-10s %-12s %-17s %-17s\n",
                        f.getId(), f.getFlightNumber(), f.getOrigin(), f.getDepartureTime(), f.getArrivalTime());
                }
            }
        } catch (Exception e) {
            System.out.println("Error fetching arrivals: " + e.getMessage());
        }
    }

    private void showDepartures(String airport) {
        try {
            List<Flight> departures = flightDAO.getAllFlights();
            departures.removeIf(f -> !f.getOrigin().equalsIgnoreCase(airport));
            if (departures.isEmpty()) {
                System.out.println("No departures from this airport.");
            } else {
                System.out.println("Departures from " + airport + ":");
                System.out.printf("%-8s %-10s %-12s %-17s %-17s\n", "FlightID", "Number", "To", "Departure", "Arrival");
                System.out.println("--------------------------------------------------------------------------");
                for (Flight f : departures) {
                    System.out.printf("%-8d %-10s %-12s %-17s %-17s\n",
                        f.getId(), f.getFlightNumber(), f.getDestination(), f.getDepartureTime(), f.getArrivalTime());
                }
            }
        } catch (Exception e) {
            System.out.println("Error fetching departures: " + e.getMessage());
        }
    }

    private void bookFromAirport(String airport) {
        System.out.print("Book as (1) Departure or (2) Arrival from this airport? ");
        String type = scanner.nextLine();
        if (type.equals("1")) {
            bookingService.bookFlightFromAirport(airport, true); // true = departure
        } else if (type.equals("2")) {
            bookingService.bookFlightFromAirport(airport, false); // false = arrival
        } else {
            System.out.println("Invalid option.");
        }
    }
} 