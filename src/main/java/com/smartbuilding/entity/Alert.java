
package com.smartbuilding.entity;

import java.time.LocalDateTime;

public class Alert {

    private int alertId;
    private int deviceId;
    private int ruleId;
    private String alertMessage;
    private String severity;
    private String status;
    private LocalDateTime triggeredAt;

    public Alert() {
    }

    public Alert(int alertId, int deviceId, int ruleId,
                 String alertMessage, String severity,
                 String status, LocalDateTime triggeredAt) {
        this.alertId = alertId;
        this.deviceId = deviceId;
        this.ruleId = ruleId;
        this.alertMessage = alertMessage;
        this.severity = severity;
        this.status = status;
        this.triggeredAt = triggeredAt;
    }

    public int getAlertId() {
        return alertId;
    }

    public void setAlertId(int alertId) {
        this.alertId = alertId;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public int getRuleId() {
        return ruleId;
    }

    public void setRuleId(int ruleId) {
        this.ruleId = ruleId;
    }

    public String getAlertMessage() {
        return alertMessage;
    }

    public void setAlertMessage(String alertMessage) {
        this.alertMessage = alertMessage;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTriggeredAt() {
        return triggeredAt;
    }

    public void setTriggeredAt(LocalDateTime triggeredAt) {
        this.triggeredAt = triggeredAt;
    }

    @Override
    public String toString() {
        return "Alert ID: " + alertId
                + "\nDevice ID: " + deviceId
                + "\nRule ID: " + ruleId
                + "\nMessage: " + alertMessage
                + "\nSeverity: " + severity
                + "\nStatus: " + status
                + "\nTriggered At: " + triggeredAt;
    }
}
