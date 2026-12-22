
package com.smartbuilding.entity;

import java.time.LocalDateTime;

public class Building {

    private int buildingId;
    private String buildingName;
    private String address;
    private String city;
    private LocalDateTime createdAt;

    // Default constructor
    public Building() {
    }

    // Parameterized constructor
    public Building(int buildingId, String buildingName,
                    String address, String city,
                    LocalDateTime createdAt) {

        this.buildingId = buildingId;
        this.buildingName = buildingName;
        this.address = address;
        this.city = city;
        this.createdAt = createdAt;
    }

    // Getters and Setters

    public int getBuildingId() {
        return buildingId;
    }

    public void setBuildingId(int buildingId) {
        this.buildingId = buildingId;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // Display building details
    @Override
    public String toString() {
        return "Building ID: " + buildingId
                + "\nBuilding Name: " + buildingName
                + "\nAddress: " + address
                + "\nCity: " + city
                + "\nCreated At: " + createdAt;
    }
}
