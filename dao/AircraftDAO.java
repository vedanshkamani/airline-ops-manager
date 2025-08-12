package dao;

import model.Aircraft;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AircraftDAO {
    public void addAircraft(Aircraft aircraft) throws SQLException {
        String sql = "INSERT INTO aircrafts (model, business_capacity, economy_capacity) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, aircraft.getModel());
            stmt.setInt(2, aircraft.getBusinessCapacity());
            stmt.setInt(3, aircraft.getEconomyCapacity());
            stmt.executeUpdate();
        }
    }

    public Aircraft getAircraftById(int id) throws SQLException {
        String sql = "SELECT * FROM aircrafts WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Aircraft(
                    rs.getInt("id"),
                    rs.getString("model"),
                    rs.getInt("business_capacity"),
                    rs.getInt("economy_capacity")
                );
            }
        }
        return null;
    }

    public List<Aircraft> getAllAircrafts() throws SQLException {
        List<Aircraft> aircrafts = new ArrayList<>();
        String sql = "SELECT * FROM aircrafts";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                aircrafts.add(new Aircraft(
                    rs.getInt("id"),
                    rs.getString("model"),
                    rs.getInt("business_capacity"),
                    rs.getInt("economy_capacity")
                ));
            }
        }
        return aircrafts;
    }

    public void updateAircraft(Aircraft aircraft) throws SQLException {
        String sql = "UPDATE aircrafts SET model = ?, business_capacity = ?, economy_capacity = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, aircraft.getModel());
            stmt.setInt(2, aircraft.getBusinessCapacity());
            stmt.setInt(3, aircraft.getEconomyCapacity());
            stmt.setInt(4, aircraft.getId());
            stmt.executeUpdate();
        }
    }

    public void deleteAircraft(int id) throws SQLException {
        String sql = "DELETE FROM aircrafts WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
} 