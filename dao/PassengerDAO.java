package dao;

import model.Passenger;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {
    public void addPassenger(Passenger passenger) throws SQLException {
        String sql = "INSERT INTO passengers (name, email, phone_number) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, passenger.getName());
            stmt.setString(2, passenger.getEmail());
            stmt.setString(3, passenger.getPhoneNumber());
            stmt.executeUpdate();
        }
    }

    public Passenger getPassengerById(int id) throws SQLException {
        String sql = "SELECT * FROM passengers WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Passenger(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone_number")
                );
            }
        }
        return null;
    }

    public List<Passenger> getAllPassengers() throws SQLException {
        List<Passenger> passengers = new ArrayList<>();
        String sql = "SELECT * FROM passengers";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                passengers.add(new Passenger(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone_number")
                ));
            }
        }
        return passengers;
    }

    public void updatePassenger(Passenger passenger) throws SQLException {
        String sql = "UPDATE passengers SET name = ?, email = ?, phone_number = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, passenger.getName());
            stmt.setString(2, passenger.getEmail());
            stmt.setString(3, passenger.getPhoneNumber());
            stmt.setInt(4, passenger.getId());
            stmt.executeUpdate();
        }
    }

    public void deletePassenger(int id) throws SQLException {
        String sql = "DELETE FROM passengers WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
} 