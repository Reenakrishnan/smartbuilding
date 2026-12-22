
package com.smartbuilding.entity;

import java.time.LocalDateTime;

public class WorkOrder {

    private int workOrderId;
    private int deviceId;
    private Integer technicianId;
    private String title;
    private String description;
    private String priority;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime assignedAt;
    private LocalDateTime closedAt;

    public WorkOrder() {
    }

    public WorkOrder(int workOrderId, int deviceId,
                     Integer technicianId, String title,
                     String description, String priority,
                     String status, LocalDateTime createdAt,
                     LocalDateTime assignedAt,
                     LocalDateTime closedAt) {
        this.workOrderId = workOrderId;
        this.deviceId = deviceId;
        this.technicianId = technicianId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.createdAt = createdAt;
        this.assignedAt = assignedAt;
        this.closedAt = closedAt;
    }

    public int getWorkOrderId() {
        return workOrderId;
    }

    public void setWorkOrderId(int workOrderId) {
        this.workOrderId = workOrderId;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public Integer getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(Integer technicianId) {
        this.technicianId = technicianId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    public LocalDateTime getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(LocalDateTime closedAt) {
        this.closedAt = closedAt;
    }

    @Override
    public String toString() {
        return "Work Order ID: " + workOrderId
                + "\nDevice ID: " + deviceId
                + "\nTechnician ID: " + technicianId
                + "\nTitle: " + title
                + "\nDescription: " + description
                + "\nPriority: " + priority
                + "\nStatus: " + status;
    }
}
