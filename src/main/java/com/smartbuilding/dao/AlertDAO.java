
package com.smartbuilding.dao;

import com.smartbuilding.entity.Alert;
import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlertDAO {

    // Create a new alert
    public boolean addAlert(Alert alert) throws SQLException {

        String sql = "INSERT INTO alert "
                + "(device_id, rule_id, alert_message, severity, status, triggered_at) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, alert.getDeviceId());
            ps.setInt(2, alert.getRuleId());
            ps.setString(3, alert.getAlertMessage());
            ps.setString(4, alert.getSeverity());
            ps.setString(5, alert.getStatus());
            ps.setTimestamp(6, Timestamp.valueOf(alert.getTriggeredAt()));

            return ps.executeUpdate() > 0;
        }
    }

    // Get all alerts
    public List<Alert> getAllAlerts() throws SQLException {

        List<Alert> alerts = new ArrayList<>();
        String sql = "SELECT * FROM alert ORDER BY triggered_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Alert alert = new Alert();

                alert.setAlertId(rs.getInt("alert_id"));
                alert.setDeviceId(rs.getInt("device_id"));
                alert.setRuleId(rs.getInt("rule_id"));
                alert.setAlertMessage(rs.getString("alert_message"));
                alert.setSeverity(rs.getString("severity"));
                alert.setStatus(rs.getString("status"));

                Timestamp timestamp = rs.getTimestamp("triggered_at");
                if (timestamp != null) {
                    alert.setTriggeredAt(timestamp.toLocalDateTime());
                }

                alerts.add(alert);
            }
        }

        return alerts;
    }

    // Update alert status
    public boolean updateAlertStatus(int alertId, String status)
            throws SQLException {

        String sql = "UPDATE alert SET status=? WHERE alert_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, alertId);

            return ps.executeUpdate() > 0;
        }
    }

    // Delete an alert
    public boolean deleteAlert(int alertId) throws SQLException {

        String sql = "DELETE FROM alert WHERE alert_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, alertId);

            return ps.executeUpdate() > 0;
        }
    }
}
