
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.AlertDAO;
import com.smartbuilding.entity.Alert;
import com.smartbuilding.service.AlertService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class AlertServiceImpl implements AlertService {

    private final AlertDAO dao = new AlertDAO();

    @Override
    public boolean addAlert(Alert alert) throws SQLException {

        List<Alert> existingAlerts = dao.getAllAlerts();

        LocalDateTime now = LocalDateTime.now();

        for (Alert existing : existingAlerts) {

            if (existing.getDeviceId() == alert.getDeviceId()
                    && existing.getRuleId() == alert.getRuleId()
                    && existing.getTriggeredAt() != null) {

                LocalDateTime alertTime = existing.getTriggeredAt();

                if (!alertTime.isAfter(now)
                        && !alertTime.isBefore(now.minusMinutes(5))) {

                    System.out.println(
                            "Duplicate alert prevented. An alert already exists "
                            + "for this device and rule within 5 minutes.");

                    return false;
                }
            }
        }

        return dao.addAlert(alert);
    }

    @Override
    public List<Alert> getAllAlerts() throws SQLException {
        return dao.getAllAlerts();
    }

    @Override
    public boolean updateAlertStatus(int alertId, String status)
            throws SQLException {
        return dao.updateAlertStatus(alertId, status);
    }

    @Override
    public boolean deleteAlert(int alertId) throws SQLException {
        return dao.deleteAlert(alertId);
    }
}
