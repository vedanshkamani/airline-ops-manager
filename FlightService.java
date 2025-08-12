import dao.FlightDAO;
import dao.AircraftDAO;
import model.Flight;
import model.Aircraft;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class FlightService {
    private final FlightDAO flightDAO;
    private final AircraftDAO aircraftDAO;
    private final Scanner scanner;
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public FlightService(FlightDAO flightDAO, AircraftDAO aircraftDAO, Scanner scanner) {
        this.flightDAO = flightDAO;
        this.aircraftDAO = aircraftDAO;
        this.scanner = scanner;
    }

    public void addFlight() {
        try {
            System.out.print("Enter flight number: ");
            String flightNumber = scanner.nextLine();
            System.out.print("Enter origin: ");
            String origin = scanner.nextLine();
            System.out.print("Enter destination: ");
            String destination = scanner.nextLine();
            System.out.print("Enter departure time (yyyy-MM-dd HH:mm): ");
            LocalDateTime departure = LocalDateTime.parse(scanner.nextLine(), dtf);
            System.out.print("Enter arrival time (yyyy-MM-dd HH:mm): ");
            LocalDateTime arrival = LocalDateTime.parse(scanner.nextLine(), dtf);
            // Select aircraft
            List<Aircraft> aircrafts = aircraftDAO.getAllAircrafts();
            if (aircrafts.isEmpty()) {
                System.out.println("No aircrafts available. Please add an aircraft first.");
                return;
            }
            System.out.println("Available aircrafts:");
            for (Aircraft a : aircrafts) {
                System.out.println("ID: " + a.getId() + ", Model: " + a.getModel() + ", Business: " + a.getBusinessCapacity() + ", Economy: " + a.getEconomyCapacity());
            }
            System.out.print("Enter aircraft ID for this flight: ");
            int aircraftId = Integer.parseInt(scanner.nextLine());
            Aircraft selectedAircraft = aircraftDAO.getAircraftById(aircraftId);
            if (selectedAircraft == null) {
                System.out.println("Invalid aircraft ID.");
                return;
            }
            int businessSeats = selectedAircraft.getBusinessCapacity();
            int economySeats = selectedAircraft.getEconomyCapacity();
            Flight flight = new Flight(0, flightNumber, origin, destination, departure, arrival, aircraftId, businessSeats, economySeats);
            flightDAO.addFlight(flight);
            System.out.println("Flight added successfully.");
        } catch (Exception e) {
            System.out.println("Error adding flight: " + e.getMessage());
        }
    }

    public void viewAllFlights() {
        try {
            List<Flight> flights = flightDAO.getAllFlights();
            if (flights.isEmpty()) {
                System.out.println("No flights found.");
            } else {
                System.out.println("\n--- Flight List ---");
                System.out.printf("%-5s %-10s %-12s %-12s %-17s %-17s %-15s %-10s %-10s\n", "ID", "Number", "Origin", "Destination", "Departure", "Arrival", "Aircraft", "Business", "Economy");
                System.out.println("--------------------------------------------------------------------------------------------------------------------------");
                for (Flight f : flights) {
                    String aircraftModel = flightDAO.getAircraftModelByFlight(f.getId());
                    System.out.printf("%-5d %-10s %-12s %-12s %-17s %-17s %-15s %-10d %-10d\n",
                        f.getId(), f.getFlightNumber(), f.getOrigin(), f.getDestination(),
                        f.getDepartureTime(), f.getArrivalTime(), aircraftModel,
                        f.getBusinessSeatsLeft(), f.getEconomySeatsLeft());
                }
            }
        } catch (Exception e) {
            System.out.println("Error retrieving flights: " + e.getMessage());
        }
    }

    public void updateFlight() {
        try {
            System.out.print("Enter flight ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());
            Flight existing = flightDAO.getFlightById(id);
            if (existing == null) {
                System.out.println("Flight not found.");
                return;
            }
            System.out.print("Enter new flight number (leave blank to keep '" + existing.getFlightNumber() + "'): ");
            String flightNumber = scanner.nextLine();
            if (flightNumber.isEmpty()) flightNumber = existing.getFlightNumber();
            System.out.print("Enter new origin (leave blank to keep '" + existing.getOrigin() + "'): ");
            String origin = scanner.nextLine();
            if (origin.isEmpty()) origin = existing.getOrigin();
            System.out.print("Enter new destination (leave blank to keep '" + existing.getDestination() + "'): ");
            String destination = scanner.nextLine();
            if (destination.isEmpty()) destination = existing.getDestination();
            System.out.print("Enter new departure time (yyyy-MM-dd HH:mm, leave blank to keep '" + existing.getDepartureTime() + "'): ");
            String depStr = scanner.nextLine();
            LocalDateTime departure = depStr.isEmpty() ? existing.getDepartureTime() : LocalDateTime.parse(depStr, dtf);
            System.out.print("Enter new arrival time (yyyy-MM-dd HH:mm, leave blank to keep '" + existing.getArrivalTime() + "'): ");
            String arrStr = scanner.nextLine();
            LocalDateTime arrival = arrStr.isEmpty() ? existing.getArrivalTime() : LocalDateTime.parse(arrStr, dtf);
            // Aircraft selection
            List<Aircraft> aircrafts = aircraftDAO.getAllAircrafts();
            for (Aircraft a : aircrafts) {
                System.out.println("ID: " + a.getId() + ", Model: " + a.getModel() + ", Business: " + a.getBusinessCapacity() + ", Economy: " + a.getEconomyCapacity());
            }
            System.out.print("Enter new aircraft ID (leave blank to keep '" + existing.getAircraftId() + "'): ");
            String aircraftIdStr = scanner.nextLine();
            int aircraftId = aircraftIdStr.isEmpty() ? existing.getAircraftId() : Integer.parseInt(aircraftIdStr);
            System.out.print("Enter new business seats left (leave blank to keep '" + existing.getBusinessSeatsLeft() + "'): ");
            String businessStr = scanner.nextLine();
            int businessSeats = businessStr.isEmpty() ? existing.getBusinessSeatsLeft() : Integer.parseInt(businessStr);
            System.out.print("Enter new economy seats left (leave blank to keep '" + existing.getEconomySeatsLeft() + "'): ");
            String economyStr = scanner.nextLine();
            int economySeats = economyStr.isEmpty() ? existing.getEconomySeatsLeft() : Integer.parseInt(economyStr);
            Flight updated = new Flight(id, flightNumber, origin, destination, departure, arrival, aircraftId, businessSeats, economySeats);
            flightDAO.updateFlight(updated);
            System.out.println("Flight updated successfully.");
        } catch (Exception e) {
            System.out.println("Error updating flight: " + e.getMessage());
        }
    }

    public void deleteFlight() {
        try {
            System.out.print("Enter flight ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());
            flightDAO.deleteFlight(id);
            System.out.println("Flight deleted successfully.");
        } catch (Exception e) {
            System.out.println("Error deleting flight: " + e.getMessage());
        }
    }
} 