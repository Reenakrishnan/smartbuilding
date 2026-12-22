
package com.smartbuilding.entity;

public class Zone {

    private int zoneId;
    private int buildingId;
    private String zoneName;
    private int floorNumber;
    private String description;

    // Default constructor
    public Zone() {
    }

    // Parameterized constructor
    public Zone(int zoneId, int buildingId,
                String zoneName, int floorNumber,
                String description) {

        this.zoneId = zoneId;
        this.buildingId = buildingId;
        this.zoneName = zoneName;
        this.floorNumber = floorNumber;
        this.description = description;
    }

    // Getters and Setters

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public int getBuildingId() {
        return buildingId;
    }

    public void setBuildingId(int buildingId) {
        this.buildingId = buildingId;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Display zone details
    @Override
    public String toString() {
        return "Zone ID: " + zoneId
                + "\nBuilding ID: " + buildingId
                + "\nZone Name: " + zoneName
                + "\nFloor Number: " + floorNumber
                + "\nDescription: " + description;
    }
}
