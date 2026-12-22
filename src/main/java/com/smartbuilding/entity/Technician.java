
package com.smartbuilding.entity;

public class Technician {

    private int technicianId;
    private String technicianName;
    private String email;
    private String phone;
    private String availability;

    public Technician() {
    }

    public Technician(int technicianId, String technicianName,
                      String email, String phone,
                      String availability) {
        this.technicianId = technicianId;
        this.technicianName = technicianName;
        this.email = email;
        this.phone = phone;
        this.availability = availability;
    }

    public int getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(int technicianId) {
        this.technicianId = technicianId;
    }

    public String getTechnicianName() {
        return technicianName;
    }

    public void setTechnicianName(String technicianName) {
        this.technicianName = technicianName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    @Override
    public String toString() {
        return "Technician ID: " + technicianId
                + "\nTechnician Name: " + technicianName
                + "\nEmail: " + email
                + "\nPhone: " + phone
                + "\nAvailability: " + availability;
    }
}
