
package com.smartbuilding.dao;

import com.smartbuilding.entity.Technician;
import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TechnicianDAO {

    // Add a new technician
    public boolean addTechnician(Technician technician) throws SQLException {

        String sql = "INSERT INTO technician "
                + "(technician_name, email, phone, availability) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, technician.getTechnicianName());
            ps.setString(2, technician.getEmail());
            ps.setString(3, technician.getPhone());
            ps.setString(4, technician.getAvailability());

            return ps.executeUpdate() > 0;
        }
    }

    // Get all technicians
    public List<Technician> getAllTechnicians() throws SQLException {

        List<Technician> technicians = new ArrayList<>();
        String sql = "SELECT * FROM technician";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Technician technician = new Technician();

                technician.setTechnicianId(rs.getInt("technician_id"));
                technician.setTechnicianName(rs.getString("technician_name"));
                technician.setEmail(rs.getString("email"));
                technician.setPhone(rs.getString("phone"));
                technician.setAvailability(rs.getString("availability"));

                technicians.add(technician);
            }
        }

        return technicians;
    }

    // Update technician details
    public boolean updateTechnician(Technician technician) throws SQLException {

        String sql = "UPDATE technician SET technician_name=?, "
                + "email=?, phone=?, availability=? "
                + "WHERE technician_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, technician.getTechnicianName());
            ps.setString(2, technician.getEmail());
            ps.setString(3, technician.getPhone());
            ps.setString(4, technician.getAvailability());
            ps.setInt(5, technician.getTechnicianId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete a technician
    public boolean deleteTechnician(int technicianId) throws SQLException {

        String sql = "DELETE FROM technician WHERE technician_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, technicianId);

            return ps.executeUpdate() > 0;
        }
    }
}
