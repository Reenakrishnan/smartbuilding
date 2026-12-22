
package com.smartbuilding.dao;

import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeviceThresholdRuleDAO {

    // Assign a threshold rule to a device
    public boolean assignRuleToDevice(int deviceId, int ruleId)
            throws SQLException {

        String sql = "INSERT INTO device_threshold_rule "
                + "(device_id, rule_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deviceId);
            ps.setInt(2, ruleId);

            return ps.executeUpdate() > 0;
        }
    }

    // Get all rules assigned to a particular device
    public List<Integer> getRulesByDevice(int deviceId)
            throws SQLException {

        List<Integer> ruleIds = new ArrayList<>();

        String sql = "SELECT rule_id FROM device_threshold_rule "
                + "WHERE device_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deviceId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ruleIds.add(rs.getInt("rule_id"));
                }
            }
        }

        return ruleIds;
    }

    // Remove a rule assigned to a device
    public boolean removeRuleFromDevice(int deviceId, int ruleId)
            throws SQLException {

        String sql = "DELETE FROM device_threshold_rule "
                + "WHERE device_id=? AND rule_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deviceId);
            ps.setInt(2, ruleId);

            return ps.executeUpdate() > 0;
        }
    }
}
