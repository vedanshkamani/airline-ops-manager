import dao.FlightDAO;
import dao.PassengerDAO;
import model.Flight;
import model.Passenger;
//import util.DBConnection;
//import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;
import dao.BookingDAO;
import model.Booking;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
// import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.File;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

public class BookingService {
    private final FlightDAO flightDAO;
    private final PassengerDAO passengerDAO;
    private final BookingDAO bookingDAO = new BookingDAO();
    private final Scanner scanner;

    public BookingService(FlightDAO flightDAO, PassengerDAO passengerDAO, Scanner scanner) {
        this.flightDAO = flightDAO;
        this.passengerDAO = passengerDAO;
        this.scanner = scanner;
    }

    public void bookFlight() {
        try {
            System.out.print("Enter origin: ");
            String origin = scanner.nextLine();
            System.out.print("Enter destination: ");
            String destination = scanner.nextLine();
            List<Flight> flights = flightDAO.getAllFlights();
            flights.removeIf(f -> !f.getOrigin().equalsIgnoreCase(origin) || !f.getDestination().equalsIgnoreCase(destination));
            if (flights.isEmpty()) {
                System.out.println("No flight available.");
                return;
            }
            System.out.println("Available flights:");
            System.out.printf("%-5s %-10s %-12s %-12s %-17s %-17s %-15s %-10s %-10s\n", "ID", "Number", "Origin", "Destination", "Departure", "Arrival", "Aircraft", "Business", "Economy");
            System.out.println("--------------------------------------------------------------------------------------------------------------------------");
            for (Flight f : flights) {
                String aircraftModel = flightDAO.getAircraftModelByFlight(f.getId());
                System.out.printf("%-5d %-10s %-12s %-12s %-17s %-17s %-15s %-10d %-10d\n",
                    f.getId(), f.getFlightNumber(), f.getOrigin(), f.getDestination(),
                    f.getDepartureTime(), f.getArrivalTime(), aircraftModel,
                    f.getBusinessSeatsLeft(), f.getEconomySeatsLeft());
            }
            System.out.print("Enter flight ID to book: ");
            int flightId = Integer.parseInt(scanner.nextLine());
            Flight selectedFlight = flightDAO.getFlightById(flightId);
            if (selectedFlight == null) {
                System.out.println("Invalid flight ID.");
                return;
            }
            System.out.print("Book class (1) Business or (2) Economy: ");
            String classChoice = scanner.nextLine();
            boolean isBusiness = classChoice.equals("1");
            if (isBusiness && selectedFlight.getBusinessSeatsLeft() <= 0) {
                System.out.println("No business class seats left.");
                return;
            }
            if (!isBusiness && selectedFlight.getEconomySeatsLeft() <= 0) {
                System.out.println("No economy class seats left.");
                return;
            }
            System.out.print("Enter passenger ID: ");
            int passengerId = Integer.parseInt(scanner.nextLine());
            Passenger passenger = passengerDAO.getPassengerById(passengerId);
            if (passenger == null) {
                System.out.println("Passenger not found. Please add new passenger.");
                System.out.print("Enter name: ");
                String name = scanner.nextLine();
                System.out.print("Enter email: ");
                String email = scanner.nextLine();
                System.out.print("Enter phone number: ");
                String phone = scanner.nextLine();
                passenger = new Passenger(0, name, email, phone);
                passengerDAO.addPassenger(passenger);
                List<Passenger> allPassengers = passengerDAO.getAllPassengers();
                for (Passenger p : allPassengers) {
                    if (p.getEmail().equalsIgnoreCase(email)) {
                        passengerId = p.getId();
                        break;
                    }
                }
            }
            String bookingClass = isBusiness ? "business" : "economy";
            Booking booking = new Booking(0, passengerId, selectedFlight.getId(), LocalDateTime.now(), bookingClass);
            bookingDAO.addBooking(booking);
            // Fetch the booking ID (assume last inserted for this passenger/flight/date/class)
            List<Booking> bookings = bookingDAO.getBookingsByPassengerId(passengerId);
            Booking latestBooking = bookings.get(bookings.size() - 1);
            String aircraftModel = flightDAO.getAircraftModelByFlight(selectedFlight.getId());
            generateTicketPDF(passenger, selectedFlight, latestBooking, aircraftModel);
            // Update seat count
            if (isBusiness) {
                selectedFlight.setBusinessSeatsLeft(selectedFlight.getBusinessSeatsLeft() - 1);
            } else {
                selectedFlight.setEconomySeatsLeft(selectedFlight.getEconomySeatsLeft() - 1);
            }
            flightDAO.updateFlight(selectedFlight);
            System.out.println("Flight booked successfully.");
        } catch (Exception e) {
            System.out.println("Error booking flight: " + e.getMessage());
        }
    }

    public void bookFlightFromAirport(String airport, boolean isDeparture) {
        try {
            List<Flight> flights = flightDAO.getAllFlights();
            if (isDeparture) {
                flights.removeIf(f -> !f.getOrigin().equalsIgnoreCase(airport));
            } else {
                flights.removeIf(f -> !f.getDestination().equalsIgnoreCase(airport));
            }
            if (flights.isEmpty()) {
                System.out.println("No flights available for this airport.");
                return;
            }
            System.out.println("Available flights:");
            System.out.printf("%-5s %-10s %-12s %-12s %-17s %-17s %-15s %-10s %-10s\n", "ID", "Number", "Origin", "Destination", "Departure", "Arrival", "Aircraft", "Business", "Economy");
            System.out.println("--------------------------------------------------------------------------------------------------------------------------");
            for (Flight f : flights) {
                String aircraftModel = flightDAO.getAircraftModelByFlight(f.getId());
                System.out.printf("%-5d %-10s %-12s %-12s %-17s %-17s %-15s %-10d %-10d\n",
                    f.getId(), f.getFlightNumber(), f.getOrigin(), f.getDestination(),
                    f.getDepartureTime(), f.getArrivalTime(), aircraftModel,
                    f.getBusinessSeatsLeft(), f.getEconomySeatsLeft());
            }
            System.out.print("Enter flight ID to book: ");
            int flightId = Integer.parseInt(scanner.nextLine());
            Flight selectedFlight = flightDAO.getFlightById(flightId);
            if (selectedFlight == null) {
                System.out.println("Invalid flight ID.");
                return;
            }
            System.out.print("Book class (1) Business or (2) Economy: ");
            String classChoice = scanner.nextLine();
            boolean isBusiness = classChoice.equals("1");
            if (isBusiness && selectedFlight.getBusinessSeatsLeft() <= 0) {
                System.out.println("No business class seats left.");
                return;
            }
            if (!isBusiness && selectedFlight.getEconomySeatsLeft() <= 0) {
                System.out.println("No economy class seats left.");
                return;
            }
            System.out.print("Enter passenger ID: ");
            int passengerId = Integer.parseInt(scanner.nextLine());
            Passenger passenger = passengerDAO.getPassengerById(passengerId);
            if (passenger == null) {
                System.out.println("Passenger not found. Please add new passenger.");
                System.out.print("Enter name: ");
                String name = scanner.nextLine();
                System.out.print("Enter email: ");
                String email = scanner.nextLine();
                System.out.print("Enter phone number: ");
                String phone = scanner.nextLine();
                passenger = new Passenger(0, name, email, phone);
                passengerDAO.addPassenger(passenger);
                List<Passenger> allPassengers = passengerDAO.getAllPassengers();
                for (Passenger p : allPassengers) {
                    if (p.getEmail().equalsIgnoreCase(email)) {
                        passengerId = p.getId();
                        break;
                    }
                }
            }
            String bookingClass = isBusiness ? "business" : "economy";
            Booking booking = new Booking(0, passengerId, selectedFlight.getId(), LocalDateTime.now(), bookingClass);
            bookingDAO.addBooking(booking);
            // Fetch the booking ID (assume last inserted for this passenger/flight/date/class)
            List<Booking> bookings = bookingDAO.getBookingsByPassengerId(passengerId);
            Booking latestBooking = bookings.get(bookings.size() - 1);
            String aircraftModel = flightDAO.getAircraftModelByFlight(selectedFlight.getId());
            generateTicketPDF(passenger, selectedFlight, latestBooking, aircraftModel);
            // Update seat count
            if (isBusiness) {
                selectedFlight.setBusinessSeatsLeft(selectedFlight.getBusinessSeatsLeft() - 1);
            } else {
                selectedFlight.setEconomySeatsLeft(selectedFlight.getEconomySeatsLeft() - 1);
            }
            flightDAO.updateFlight(selectedFlight);
            System.out.println("Flight booked successfully.");
        } catch (Exception e) {
            System.out.println("Error booking flight: " + e.getMessage());
        }
    }

    public void viewAllBookings() {
        try {
            List<Booking> bookings = bookingDAO.getAllBookings();
            if (bookings.isEmpty()) {
                System.out.println("No bookings found.");
            } else {
                System.out.println("\n--- All Bookings ---");
                System.out.printf("%-5s %-20s %-10s %-10s %-10s %-20s %-20s\n", "ID", "Passenger", "Flight", "Class", "Date", "Origin", "Destination");
                System.out.println("------------------------------------------------------------------------------------------------------");
                for (Booking b : bookings) {
                    Passenger p = passengerDAO.getPassengerById(b.getPassengerId());
                    Flight f = flightDAO.getFlightById(b.getFlightId());
                    System.out.printf("%-5d %-20s %-10s %-10s %-10s %-20s %-20s\n",
                        b.getId(),
                        p != null ? p.getName() : "?",
                        f != null ? f.getFlightNumber() : "?",
                        b.getBookingClass(),
                        b.getBookingDate().toLocalDate(),
                        f != null ? f.getOrigin() : "?",
                        f != null ? f.getDestination() : "?");
                }
            }
        } catch (Exception e) {
            System.out.println("Error retrieving bookings: " + e.getMessage());
        }
    }

    public void viewBookingsByPassenger() {
        try {
            System.out.print("Enter passenger ID: ");
            int passengerId = Integer.parseInt(scanner.nextLine());
            List<Booking> bookings = bookingDAO.getBookingsByPassengerId(passengerId);
            if (bookings.isEmpty()) {
                System.out.println("No bookings found for this passenger.");
            } else {
                System.out.println("\n--- Bookings for Passenger ID " + passengerId + " ---");
                System.out.printf("%-5s %-10s %-10s %-10s %-20s %-20s\n", "ID", "Flight", "Class", "Date", "Origin", "Destination");
                System.out.println("-----------------------------------------------------------------------------------");
                for (Booking b : bookings) {
                    Flight f = flightDAO.getFlightById(b.getFlightId());
                    System.out.printf("%-5d %-10s %-10s %-10s %-20s %-20s\n",
                        b.getId(),
                        f != null ? f.getFlightNumber() : "?",
                        b.getBookingClass(),
                        b.getBookingDate().toLocalDate(),
                        f != null ? f.getOrigin() : "?",
                        f != null ? f.getDestination() : "?");
                }
            }
        } catch (Exception e) {
            System.out.println("Error retrieving bookings: " + e.getMessage());
        }
    }

    public void cancelBooking() {
        try {
            System.out.print("Enter booking ID to cancel: ");
            int bookingId = Integer.parseInt(scanner.nextLine());
            Booking booking = bookingDAO.getBookingById(bookingId);
            if (booking == null) {
                System.out.println("Booking not found.");
                return;
            }
            Flight flight = flightDAO.getFlightById(booking.getFlightId());
            if (flight == null) {
                System.out.println("Associated flight not found.");
                return;
            }
            // Increment seat count
            if ("business".equalsIgnoreCase(booking.getBookingClass())) {
                flight.setBusinessSeatsLeft(flight.getBusinessSeatsLeft() + 1);
            } else {
                flight.setEconomySeatsLeft(flight.getEconomySeatsLeft() + 1);
            }
            flightDAO.updateFlight(flight);
            bookingDAO.deleteBooking(bookingId);
            System.out.println("Booking cancelled and seat count updated.");
        } catch (Exception e) {
            System.out.println("Error cancelling booking: " + e.getMessage());
        }
    }

    public static void generateTicketPDF(Passenger passenger, Flight flight, Booking booking, String aircraftModel) {
        try {
            PDDocument document = new PDDocument();
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);
            PDPageContentStream content = new PDPageContentStream(document, page);

            float margin = 40;
            float width = page.getMediaBox().getWidth() - 2 * margin;
            float height = page.getMediaBox().getHeight() - 2 * margin;

            // Draw outer border
            content.setStrokingColor(0f/255f, 102f/255f, 204f/255f);
            content.setLineWidth(2);
            content.addRect(margin, margin, width, height);
            content.stroke();

            // Header
            content.setNonStrokingColor(230f/255f, 240f/255f, 255f/255f);
            content.addRect(margin, page.getMediaBox().getHeight() - margin - 60, width, 60);
            content.fill();
            content.setNonStrokingColor(0f, 0f, 0f);
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_BOLD, 28);
            content.newLineAtOffset(margin + width / 2 - 90, page.getMediaBox().getHeight() - margin - 35);
            content.showText("FLIGHT TICKET");
            content.endText();
            content.setStrokingColor(0f/255f, 102f/255f, 204f/255f);
            content.setLineWidth(1.5f);
            content.moveTo(margin + 10, page.getMediaBox().getHeight() - margin - 65);
            content.lineTo(margin + width - 10, page.getMediaBox().getHeight() - margin - 65);
            content.stroke();

            // Table setup
            float tableTopY = page.getMediaBox().getHeight() - margin - 100;
            float tableLeftX = margin + 30;
            float tableWidth = width - 60;
            float rowHeight = 32;
            float col1Width = 140;
            float col2Width = tableWidth - col1Width;
            int numRows = 8;

            // Table headers and values
            String[] labels = {
                "Passenger Name", "Email", "Phone",
                "Flight Number", "Aircraft", "From -> To",
                "Departure -> Arrival", "Class / Booking ID"
            };
            String[] values = {
                passenger.getName(),
                passenger.getEmail(),
                passenger.getPhoneNumber(),
                flight.getFlightNumber(),
                aircraftModel,
                flight.getOrigin() + " -> " + flight.getDestination(),
                flight.getDepartureTime() + " -> " + flight.getArrivalTime(),
                booking.getBookingClass() + " / " + booking.getId()
            };

            // Draw table rows and columns
            content.setStrokingColor(180f/255f, 180f/255f, 180f/255f);
            content.setLineWidth(1f);
            for (int i = 0; i <= numRows; i++) {
                float y = tableTopY - i * rowHeight;
                content.moveTo(tableLeftX, y);
                content.lineTo(tableLeftX + tableWidth, y);
            }
            content.stroke();
            for (int i = 0; i <= 1; i++) {
                float x = tableLeftX + i * col1Width;
                content.moveTo(x, tableTopY);
                content.lineTo(x, tableTopY - numRows * rowHeight);
            }
            float x2 = tableLeftX + col1Width + col2Width;
            content.moveTo(x2, tableTopY);
            content.lineTo(x2, tableTopY - numRows * rowHeight);
            content.stroke();

            // Fill table cells with text
            float fontSize = 13f;
            float cellMargin = 8f;
            float textYOffset = (rowHeight - fontSize) / 2 + fontSize - 2; // -2 for fine-tuning
            for (int i = 0; i < numRows; i++) {
                float y = tableTopY - i * rowHeight - textYOffset;
                // Label (bold)
                content.beginText();
                content.setFont(PDType1Font.HELVETICA_BOLD, fontSize);
                content.newLineAtOffset(tableLeftX + cellMargin, y);
                content.showText(labels[i]);
                content.endText();
                // Value
                content.beginText();
                content.setFont(PDType1Font.HELVETICA, fontSize);
                content.newLineAtOffset(tableLeftX + col1Width + cellMargin, y);
                content.showText(values[i]);
                content.endText();
            }

            // Booking date row (outside table)
            float dateY = tableTopY - numRows * rowHeight - 20;
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_BOLD, 13);
            content.newLineAtOffset(tableLeftX, dateY);
            content.showText("Booking Date:");
            content.endText();
            content.beginText();
            content.setFont(PDType1Font.HELVETICA, 13);
            content.newLineAtOffset(tableLeftX + col1Width + cellMargin, dateY);
            content.showText(booking.getBookingDate().toString());
            content.endText();

            // Generate QR code with all ticket info
            String qrData = "Passenger: " + passenger.getName() + ", Email: " + passenger.getEmail() + ", Phone: " + passenger.getPhoneNumber()
                    + ", Flight: " + flight.getFlightNumber() + ", Aircraft: " + aircraftModel
                    + ", From: " + flight.getOrigin() + ", To: " + flight.getDestination()
                    + ", Departure: " + flight.getDepartureTime() + ", Arrival: " + flight.getArrivalTime()
                    + ", Class: " + booking.getBookingClass() + ", Booking ID: " + booking.getId()
                    + ", Booking Date: " + booking.getBookingDate();
            int qrSize = 120;
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.MARGIN, 1);
            QRCodeWriter qrWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrWriter.encode(qrData, BarcodeFormat.QR_CODE, qrSize, qrSize, hints);
            BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
            PDImageXObject pdImage = PDImageXObject.createFromByteArray(document, bufferedImageToByteArray(qrImage), "qr");
            float qrX = tableLeftX + tableWidth - qrSize;
            float qrY = margin + 60;
            content.drawImage(pdImage, qrX, qrY, qrSize, qrSize);

            // Footer
            content.setStrokingColor(0f/255f, 102f/255f, 204f/255f);
            content.setLineWidth(1f);
            content.moveTo(margin + 10, margin + 30);
            content.lineTo(margin + width - 10, margin + 30);
            content.stroke();
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_OBLIQUE, 11);
            content.setNonStrokingColor(100f/255f, 100f/255f, 100f/255f);
            content.newLineAtOffset(margin + width / 2 - 90, margin + 15);
            content.showText("Thank you for booking with AirlineOps!");
            content.endText();
            content.setNonStrokingColor(0f, 0f, 0f);

            content.close();
            String filename = "ticket_" + booking.getId() + ".pdf";
            document.save(new File(filename));
            document.close();
            System.out.println("Ticket saved as " + filename);
        } catch (WriterException e) {
            System.out.println("Error generating QR code: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error generating PDF ticket: " + e.getMessage());
        }
    }

    // Helper method to convert BufferedImage to byte[]
    private static byte[] bufferedImageToByteArray(BufferedImage image) throws java.io.IOException {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        javax.imageio.ImageIO.write(image, "PNG", baos);
        return baos.toByteArray();
    }
} 