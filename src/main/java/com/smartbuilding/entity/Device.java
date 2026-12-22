
package com.smartbuilding.entity;

import java.time.LocalDateTime;

public class Device {

    private int deviceId;
    private int zoneId;
    private String deviceName;
    private String serialNumber;
    private String deviceType;
    private String status;
    private LocalDateTime installedAt;
    private LocalDateTime lastSeenAt;

    public Device() {
    }

    public Device(int deviceId, int zoneId, String deviceName,
                  String serialNumber, String deviceType,
                  String status, LocalDateTime installedAt,
                  LocalDateTime lastSeenAt) {
        this.deviceId = deviceId;
        this.zoneId = zoneId;
        this.deviceName = deviceName;
        this.serialNumber = serialNumber;
        this.deviceType = deviceType;
        this.status = status;
        this.installedAt = installedAt;
        this.lastSeenAt = lastSeenAt;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getInstalledAt() {
        return installedAt;
    }

    public void setInstalledAt(LocalDateTime installedAt) {
        this.installedAt = installedAt;
    }

    public LocalDateTime getLastSeenAt() {
        return lastSeenAt;
    }

    public void setLastSeenAt(LocalDateTime lastSeenAt) {
        this.lastSeenAt = lastSeenAt;
    }

    @Override
    public String toString() {
        return "Device ID: " + deviceId
                + "\nZone ID: " + zoneId
                + "\nDevice Name: " + deviceName
                + "\nSerial Number: " + serialNumber
                + "\nDevice Type: " + deviceType
                + "\nStatus: " + status;
    }
}
