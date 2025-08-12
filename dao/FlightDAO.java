package dao;

import model.Flight;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {
    public void addFlight(Flight flight) throws SQLException {
        String sql = "INSERT INTO flights (flight_number, origin, destination, departure_time, arrival_time, aircraft_id, business_seats_left, economy_seats_left) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, flight.getFlightNumber());
            stmt.setString(2, flight.getOrigin());
            stmt.setString(3, flight.getDestination());
            stmt.setTimestamp(4, Timestamp.valueOf(flight.getDepartureTime()));
            stmt.setTimestamp(5, Timestamp.valueOf(flight.getArrivalTime()));
            stmt.setInt(6, flight.getAircraftId());
            stmt.setInt(7, flight.getBusinessSeatsLeft());
            stmt.setInt(8, flight.getEconomySeatsLeft());
            stmt.executeUpdate();
        }
    }

    public Flight getFlightById(int id) throws SQLException {
        String sql = "SELECT * FROM flights WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Flight(
                    rs.getInt("id"),
                    rs.getString("flight_number"),
                    rs.getString("origin"),
                    rs.getString("destination"),
                    rs.getTimestamp("departure_time").toLocalDateTime(),
                    rs.getTimestamp("arrival_time").toLocalDateTime(),
                    rs.getInt("aircraft_id"),
                    rs.getInt("business_seats_left"),
                    rs.getInt("economy_seats_left")
                );
            }
        }
        return null;
    }

    public List<Flight> getAllFlights() throws SQLException {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flights";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                flights.add(new Flight(
                    rs.getInt("id"),
                    rs.getString("flight_number"),
                    rs.getString("origin"),
                    rs.getString("destination"),
                    rs.getTimestamp("departure_time").toLocalDateTime(),
                    rs.getTimestamp("arrival_time").toLocalDateTime(),
                    rs.getInt("aircraft_id"),
                    rs.getInt("business_seats_left"),
                    rs.getInt("economy_seats_left")
                ));
            }
        }
        return flights;
    }

    public void updateFlight(Flight flight) throws SQLException {
        String sql = "UPDATE flights SET flight_number = ?, origin = ?, destination = ?, departure_time = ?, arrival_time = ?, aircraft_id = ?, business_seats_left = ?, economy_seats_left = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, flight.getFlightNumber());
            stmt.setString(2, flight.getOrigin());
            stmt.setString(3, flight.getDestination());
            stmt.setTimestamp(4, Timestamp.valueOf(flight.getDepartureTime()));
            stmt.setTimestamp(5, flight.getArrivalTime() != null ? Timestamp.valueOf(flight.getArrivalTime()) : null);
            stmt.setInt(6, flight.getAircraftId());
            stmt.setInt(7, flight.getBusinessSeatsLeft());
            stmt.setInt(8, flight.getEconomySeatsLeft());
            stmt.setInt(9, flight.getId());
            stmt.executeUpdate();
        }
    }

    public void deleteFlight(int id) throws SQLException {
        String sql = "DELETE FROM flights WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    // Get aircraft model name for a flight
    public String getAircraftModelByFlight(int flightId) throws SQLException {
        String sql = "SELECT a.model FROM flights f JOIN aircrafts a ON f.aircraft_id = a.id WHERE f.id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, flightId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("model");
            }
        }
        return null;
    }
} 