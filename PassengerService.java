import dao.PassengerDAO;
import model.Passenger;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class PassengerService {
    private final PassengerDAO passengerDAO;
    private final Scanner scanner;

    public PassengerService(PassengerDAO passengerDAO, Scanner scanner) {
        this.passengerDAO = passengerDAO;
        this.scanner = scanner;
    }

    public void addPassenger() {
        try {
            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine();
            Passenger passenger = new Passenger(0, name, email, phone);
            passengerDAO.addPassenger(passenger);
            System.out.println("Passenger added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding passenger: " + e.getMessage());
        }
    }

    public void viewAllPassengers() {
        try {
            List<Passenger> passengers = passengerDAO.getAllPassengers();
            if (passengers.isEmpty()) {
                System.out.println("No passengers found.");
            } else {
                System.out.println("\n--- Passenger List ---");
                System.out.printf("%-5s %-20s %-30s %-15s\n", "ID", "Name", "Email", "Phone");
                System.out.println("--------------------------------------------------------------------------");
                for (Passenger p : passengers) {
                    System.out.printf("%-5d %-20s %-30s %-15s\n", p.getId(), p.getName(), p.getEmail(), p.getPhoneNumber());
                }
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving passengers: " + e.getMessage());
        }
    }

    public void updatePassenger() {
        try {
            System.out.print("Enter passenger ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());
            Passenger existing = passengerDAO.getPassengerById(id);
            if (existing == null) {
                System.out.println("Passenger not found.");
                return;
            }
            System.out.print("Enter new name (leave blank to keep '" + existing.getName() + "'): ");
            String name = scanner.nextLine();
            if (name.isEmpty()) name = existing.getName();
            System.out.print("Enter new email (leave blank to keep '" + existing.getEmail() + "'): ");
            String email = scanner.nextLine();
            if (email.isEmpty()) email = existing.getEmail();
            System.out.print("Enter new phone number (leave blank to keep '" + existing.getPhoneNumber() + "'): ");
            String phone = scanner.nextLine();
            if (phone.isEmpty()) phone = existing.getPhoneNumber();
            Passenger updated = new Passenger(id, name, email, phone);
            passengerDAO.updatePassenger(updated);
            System.out.println("Passenger updated successfully.");
        } catch (SQLException e) {
            System.out.println("Error updating passenger: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        }
    }

    public void deletePassenger() {
        try {
            System.out.print("Enter passenger ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());
            passengerDAO.deletePassenger(id);
            System.out.println("Passenger deleted successfully.");
        } catch (SQLException e) {
            System.out.println("Error deleting passenger: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format.");
        }
    }
} 