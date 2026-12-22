
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.DeviceDAO;
import com.smartbuilding.dao.ReadingDAO;
import com.smartbuilding.dao.ThresholdRuleDAO;
import com.smartbuilding.dao.DeviceThresholdRuleDAO;

import com.smartbuilding.entity.Device;
import com.smartbuilding.entity.Reading;
import com.smartbuilding.entity.ThresholdRule;
import com.smartbuilding.entity.Alert;

import com.smartbuilding.exception.InvalidReadingException;
import com.smartbuilding.service.ReadingService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class ReadingServiceImpl implements ReadingService {

    private final ReadingDAO dao;
    private final DeviceDAO deviceDAO;
    private final ThresholdRuleDAO ruleDAO;
    private final DeviceThresholdRuleDAO deviceRuleDAO;
    private final AlertServiceImpl alertService;

    // Default constructor for MainModule
    public ReadingServiceImpl() {
        this(
            new ReadingDAO(),
            new DeviceDAO(),
            new ThresholdRuleDAO(),
            new DeviceThresholdRuleDAO(),
            new AlertServiceImpl()
        );
    }

    // Constructor injection for Mockito
    public ReadingServiceImpl(
            ReadingDAO dao,
            DeviceDAO deviceDAO,
            ThresholdRuleDAO ruleDAO,
            DeviceThresholdRuleDAO deviceRuleDAO,
            AlertServiceImpl alertService) {

        this.dao = dao;
        this.deviceDAO = deviceDAO;
        this.ruleDAO = ruleDAO;
        this.deviceRuleDAO = deviceRuleDAO;
        this.alertService = alertService;
    }

    // FR2: Simulate sensor reading
    public boolean simulateReading(
            int deviceId,
            String metricType,
            BigDecimal readingValue,
            String unit)
            throws SQLException, InvalidReadingException {

        Reading reading = new Reading();

        reading.setDeviceId(deviceId);
        reading.setMetricType(metricType);
        reading.setReadingValue(readingValue);
        reading.setUnit(unit);
        reading.setRecordedAt(LocalDateTime.now());

        return addReading(reading);
    }

    // Validate and save sensor reading
    @Override
    public boolean addReading(Reading reading)
            throws SQLException, InvalidReadingException {

        if (reading == null || reading.getReadingValue() == null) {
            throw new InvalidReadingException(
                    "Reading value cannot be empty.");
        }

        if (reading.getMetricType() == null
                || reading.getMetricType().trim().isEmpty()) {
            throw new InvalidReadingException(
                    "Metric type cannot be empty.");
        }

        BigDecimal value = reading.getReadingValue();
        String metric = reading.getMetricType();

        if ("TEMPERATURE".equalsIgnoreCase(metric)) {

            if (value.compareTo(new BigDecimal("-50")) < 0
                    || value.compareTo(new BigDecimal("100")) > 0) {

                throw new InvalidReadingException(
                        "Temperature must be between -50 and 100 degrees.");
            }

        } else if ("ENERGY".equalsIgnoreCase(metric)) {

            if (value.compareTo(BigDecimal.ZERO) < 0) {
                throw new InvalidReadingException(
                        "Energy reading cannot be negative.");
            }

        } else {
            throw new InvalidReadingException(
                    "Unsupported metric type.");
        }

        if (reading.getRecordedAt() == null) {
            reading.setRecordedAt(LocalDateTime.now());
        }

        boolean saved = dao.addReading(reading);

        if (saved) {

            updateDeviceLastSeen(reading);

            // FR3: Check assigned threshold rules
            evaluateThresholdRules(reading);
        }

        return saved;
    }

    // Update device status and last-seen time
    private void updateDeviceLastSeen(Reading reading)
            throws SQLException {

        List<Device> devices = deviceDAO.getAllDevices();

        for (Device device : devices) {

            if (device.getDeviceId() == reading.getDeviceId()) {

                device.setLastSeenAt(reading.getRecordedAt());
                device.setStatus("ONLINE");

                deviceDAO.updateDevice(device);
                break;
            }
        }
    }

    // FR3: Evaluate threshold rules and generate alerts
    private void evaluateThresholdRules(Reading reading)
            throws SQLException {

        List<Integer> assignedRuleIds =
                deviceRuleDAO.getRulesByDevice(reading.getDeviceId());

        List<ThresholdRule> allRules =
                ruleDAO.getAllThresholdRules();

        for (Integer ruleId : assignedRuleIds) {

            for (ThresholdRule rule : allRules) {

                if (rule.getRuleId() != ruleId) {
                    continue;
                }

                if (!rule.getMetricType().equalsIgnoreCase(
                        reading.getMetricType())) {
                    continue;
                }

                if (isThresholdBreached(
                        reading.getReadingValue(),
                        rule.getComparisonOperator(),
                        rule.getThresholdValue())) {

                    Alert alert = new Alert();

                    alert.setDeviceId(reading.getDeviceId());
                    alert.setRuleId(rule.getRuleId());

                    alert.setAlertMessage(
                            "Threshold breached: "
                            + rule.getRuleName()
                            + ". Reading value: "
                            + reading.getReadingValue()
                            + " " + reading.getUnit());

                    alert.setSeverity(rule.getSeverity());
                    alert.setStatus("ACTIVE");
                    alert.setTriggeredAt(LocalDateTime.now());

                    alertService.addAlert(alert);

                    System.out.println(
                            "Threshold breached! Alert generated.");
                }
            }
        }
    }

    // Compare sensor reading with threshold value
    private boolean isThresholdBreached(
            BigDecimal readingValue,
            String operator,
            BigDecimal thresholdValue) {

        int result = readingValue.compareTo(thresholdValue);

        switch (operator) {

            case ">":
                return result > 0;

            case "<":
                return result < 0;

            case ">=":
                return result >= 0;

            case "<=":
                return result <= 0;

            case "=":
                return result == 0;

            default:
                return false;
        }
    }

    @Override
    public List<Reading> getAllReadings() throws SQLException {
        return dao.getAllReadings();
    }

    @Override
    public List<Reading> getReadingsByDevice(int deviceId)
            throws SQLException {
        return dao.getReadingsByDevice(deviceId);
    }

    @Override
    public boolean deleteReading(long readingId) throws SQLException {
        return dao.deleteReading(readingId);
    }
}
