import dao.AircraftDAO;
import model.Aircraft;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class AircraftService {
    private final AircraftDAO aircraftDAO;
    private final Scanner scanner;

    public AircraftService(AircraftDAO aircraftDAO, Scanner scanner) {
        this.aircraftDAO = aircraftDAO;
        this.scanner = scanner;
    }

    public void menu() {
        while (true) {
            System.out.println("\n--- Aircraft Operations ---");
            System.out.println("1. Add Aircraft");
            System.out.println("2. View All Aircrafts");
            System.out.println("3. Update Aircraft");
            System.out.println("4. Delete Aircraft");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    addAircraft();
                    break;
                case 2:
                    viewAllAircrafts();
                    break;
                case 3:
                    updateAircraft();
                    break;
                case 4:
                    deleteAircraft();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    public void addAircraft() {
        try {
            System.out.print("Enter aircraft model: ");
            String model = scanner.nextLine();
            System.out.print("Enter business class capacity: ");
            int business = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter economy class capacity: ");
            int economy = Integer.parseInt(scanner.nextLine());
            Aircraft aircraft = new Aircraft(0, model, business, economy);
            aircraftDAO.addAircraft(aircraft);
            System.out.println("Aircraft added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding aircraft: " + e.getMessage());
        }
    }

    public void viewAllAircrafts() {
        try {
            List<Aircraft> aircrafts = aircraftDAO.getAllAircrafts();
            if (aircrafts.isEmpty()) {
                System.out.println("No aircrafts found.");
            } else {
                System.out.println("\n--- Aircraft List ---");
                System.out.printf("%-5s %-20s %-15s %-15s\n", "ID", "Model", "Business", "Economy");
                System.out.println("----------------------------------------------------------");
                for (Aircraft a : aircrafts) {
                    System.out.printf("%-5d %-20s %-15d %-15d\n", a.getId(), a.getModel(), a.getBusinessCapacity(), a.getEconomyCapacity());
                }
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving aircrafts: " + e.getMessage());
        }
    }

    public void updateAircraft() {
        try {
            System.out.print("Enter aircraft ID to update: ");
            int id = Integer.parseInt(scanner.nextLine());
            Aircraft existing = aircraftDAO.getAircraftById(id);
            if (existing == null) {
                System.out.println("Aircraft not found.");
                return;
            }
            System.out.print("Enter new model (leave blank to keep '" + existing.getModel() + "'): ");
            String model = scanner.nextLine();
            if (model.isEmpty()) model = existing.getModel();
            System.out.print("Enter new business class capacity (leave blank to keep '" + existing.getBusinessCapacity() + "'): ");
            String businessStr = scanner.nextLine();
            int business = businessStr.isEmpty() ? existing.getBusinessCapacity() : Integer.parseInt(businessStr);
            System.out.print("Enter new economy class capacity (leave blank to keep '" + existing.getEconomyCapacity() + "'): ");
            String economyStr = scanner.nextLine();
            int economy = economyStr.isEmpty() ? existing.getEconomyCapacity() : Integer.parseInt(economyStr);
            Aircraft updated = new Aircraft(id, model, business, economy);
            aircraftDAO.updateAircraft(updated);
            System.out.println("Aircraft updated successfully.");
        } catch (SQLException e) {
            System.out.println("Error updating aircraft: " + e.getMessage());
        }
    }

    public void deleteAircraft() {
        try {
            System.out.print("Enter aircraft ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());
            aircraftDAO.deleteAircraft(id);
            System.out.println("Aircraft deleted successfully.");
        } catch (SQLException e) {
            System.out.println("Error deleting aircraft: " + e.getMessage());
        }
    }
} 