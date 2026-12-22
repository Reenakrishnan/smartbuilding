
package com.smartbuilding.service;

import com.smartbuilding.entity.Alert;

import java.sql.SQLException;
import java.util.List;

public interface AlertService {

    // Add a new alert
    boolean addAlert(Alert alert) throws SQLException;

    // View all alerts
    List<Alert> getAllAlerts() throws SQLException;

    // Update alert status
    boolean updateAlertStatus(int alertId, String status)
            throws SQLException;

    // Delete an alert
    boolean deleteAlert(int alertId) throws SQLException;
}
