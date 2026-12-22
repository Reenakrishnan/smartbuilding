package com.smartbuilding.main;

import com.smartbuilding.entity.Building;
import com.smartbuilding.entity.Zone;
import com.smartbuilding.entity.Device;
import com.smartbuilding.entity.WorkOrder;
import com.smartbuilding.entity.ThresholdRule;
import com.smartbuilding.entity.Alert;

import com.smartbuilding.exception.InvalidReadingException;
import com.smartbuilding.exception.InvalidWorkOrderStatusException;
import com.smartbuilding.exception.TechnicianUnavailableException;

import com.smartbuilding.service.impl.BuildingServiceImpl;
import com.smartbuilding.service.impl.ZoneServiceImpl;
import com.smartbuilding.service.impl.DeviceServiceImpl;
import com.smartbuilding.service.impl.EnergyServiceImpl;
import com.smartbuilding.service.impl.ReadingServiceImpl;
import com.smartbuilding.service.impl.WorkOrderServiceImpl;
import com.smartbuilding.service.impl.ThresholdRuleServiceImpl;
import com.smartbuilding.service.impl.DeviceThresholdRuleServiceImpl;
import com.smartbuilding.service.impl.AlertServiceImpl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MainModule {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n======================================");
            System.out.println(" SMART BUILDING ENERGY MONITOR");
            System.out.println("======================================");
            System.out.println("1. Building Management");
            System.out.println("2. Zone Management");
            System.out.println("3. Device Management");
            System.out.println("4. Sensor Reading Management");
            System.out.println("5. Threshold Rule Management");
            System.out.println("6. Alert Management");
            System.out.println("7. Work Order Management");
            System.out.println("8. Energy Consumption and Cost");
            System.out.println("9. Reports");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        showBuildingMenu(scanner);
                        break;
                    case 2:
                        showZoneMenu(scanner);
                        break;
                    case 3:
                        showDeviceMenu(scanner);
                        break;
                    case 4:
                        showSensorReadingMenu(scanner);
                        break;
                    case 5:
                        showThresholdRuleMenu(scanner);
                        break;
                    case 6:
                        showAlertMenu(scanner);
                        break;
                    case 7:
                        showWorkOrderMenu(scanner);
                        break;
                    case 8:
                        showEnergyReport(scanner);
                        break;
                    case 9:
                        showReports(scanner);
                        break;
                    case 0:
                        System.out.println("Exiting Smart Building Monitor.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter a valid number.");
            }
        } while (choice != 0);

        scanner.close();
    }

    // ==========================================
    // BUILDING MANAGEMENT
    // ==========================================

    private static void showBuildingMenu(Scanner scanner) {

        BuildingServiceImpl service = new BuildingServiceImpl();
        int choice = -1;

        do {
            System.out.println("\n===== BUILDING MANAGEMENT =====");
            System.out.println("1. Add Building");
            System.out.println("2. View All Buildings");
            System.out.println("3. Update Building");
            System.out.println("4. Delete Building");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addBuilding(scanner, service);
                        break;
                    case 2:
                        viewBuildings(service);
                        break;
                    case 3:
                        updateBuilding(scanner, service);
                        break;
                    case 4:
                        deleteBuilding(scanner, service);
                        break;
                    case 0:
                        System.out.println("Returning to main menu.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter valid numeric values.");
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void addBuilding(
            Scanner scanner, BuildingServiceImpl service) throws SQLException {

        Building building = new Building();

        System.out.println("\n===== ADD BUILDING =====");

        System.out.print("Enter Building Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine().trim();

        System.out.print("Enter City: ");
        String city = scanner.nextLine().trim();

        if (name.isEmpty() || address.isEmpty() || city.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        building.setBuildingName(name);
        building.setAddress(address);
        building.setCity(city);

        if (service.addBuilding(building)) {
            System.out.println("Building added successfully!");
        } else {
            System.out.println("Unable to add building.");
        }
    }

    private static void viewBuildings(BuildingServiceImpl service)
            throws SQLException {

        System.out.println("\n===== ALL BUILDINGS =====");

        List<Building> buildings = service.getAllBuildings();

        if (buildings.isEmpty()) {
            System.out.println("No buildings found.");
            return;
        }

        for (Building b : buildings) {
            System.out.println("\nBuilding ID: " + b.getBuildingId());
            System.out.println("Building Name: " + b.getBuildingName());
            System.out.println("Address: " + b.getAddress());
            System.out.println("City: " + b.getCity());
            System.out.println("----------------------------");
        }
    }

    private static void updateBuilding(
            Scanner scanner, BuildingServiceImpl service) throws SQLException {

        System.out.println("\n===== UPDATE BUILDING =====");

        System.out.print("Enter Building ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0) {
            System.out.println("Invalid Building ID.");
            return;
        }

        Building b = new Building();
        b.setBuildingId(id);

        System.out.print("Enter New Building Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter New Address: ");
        String address = scanner.nextLine().trim();

        System.out.print("Enter New City: ");
        String city = scanner.nextLine().trim();

        if (name.isEmpty() || address.isEmpty() || city.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        b.setBuildingName(name);
        b.setAddress(address);
        b.setCity(city);

        if (service.updateBuilding(b)) {
            System.out.println("Building updated successfully!");
        } else {
            System.out.println("Building ID not found.");
        }
    }

    private static void deleteBuilding(
            Scanner scanner, BuildingServiceImpl service) throws SQLException {

        System.out.println("\n===== DELETE BUILDING =====");

        System.out.print("Enter Building ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0) {
            System.out.println("Invalid Building ID.");
            return;
        }

        System.out.print("Are you sure? (Y/N): ");
        if (!scanner.nextLine().equalsIgnoreCase("Y")) {
            System.out.println("Delete cancelled.");
            return;
        }

        if (service.deleteBuilding(id)) {
            System.out.println("Building deleted successfully!");
        } else {
            System.out.println("Building ID not found.");
        }
    }

    // ==========================================
    // ZONE MANAGEMENT
    // ==========================================

    private static void showZoneMenu(Scanner scanner) {

        ZoneServiceImpl service = new ZoneServiceImpl();
        int choice = -1;

        do {
            System.out.println("\n===== ZONE MANAGEMENT =====");
            System.out.println("1. Add Zone");
            System.out.println("2. View All Zones");
            System.out.println("3. Update Zone");
            System.out.println("4. Delete Zone");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addZone(scanner, service);
                        break;
                    case 2:
                        viewZones(service);
                        break;
                    case 3:
                        updateZone(scanner, service);
                        break;
                    case 4:
                        deleteZone(scanner, service);
                        break;
                    case 0:
                        System.out.println("Returning to main menu.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter valid numeric values.");
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void addZone(
            Scanner scanner, ZoneServiceImpl service) throws SQLException {

        Zone zone = new Zone();

        System.out.println("\n===== ADD ZONE =====");

        System.out.print("Enter Building ID: ");
        int buildingId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Zone Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Floor Number: ");
        int floor = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Description: ");
        String description = scanner.nextLine().trim();

        if (buildingId <= 0 || floor < 0
                || name.isEmpty() || description.isEmpty()) {
            System.out.println("Please enter valid zone details.");
            return;
        }

        zone.setBuildingId(buildingId);
        zone.setZoneName(name);
        zone.setFloorNumber(floor);
        zone.setDescription(description);

        if (service.addZone(zone)) {
            System.out.println("Zone added successfully!");
        } else {
            System.out.println("Unable to add zone.");
        }
    }

    private static void viewZones(ZoneServiceImpl service)
            throws SQLException {

        System.out.println("\n===== ALL ZONES =====");

        List<Zone> zones = service.getAllZones();

        if (zones.isEmpty()) {
            System.out.println("No zones found.");
            return;
        }

        for (Zone z : zones) {
            System.out.println("\nZone ID: " + z.getZoneId());
            System.out.println("Building ID: " + z.getBuildingId());
            System.out.println("Zone Name: " + z.getZoneName());
            System.out.println("Floor Number: " + z.getFloorNumber());
            System.out.println("Description: " + z.getDescription());
            System.out.println("----------------------------");
        }
    }

    private static void updateZone(
            Scanner scanner, ZoneServiceImpl service) throws SQLException {

        System.out.println("\n===== UPDATE ZONE =====");

        System.out.print("Enter Zone ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter New Building ID: ");
        int buildingId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter New Zone Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter New Floor Number: ");
        int floor = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter New Description: ");
        String description = scanner.nextLine().trim();

        if (id <= 0 || buildingId <= 0 || floor < 0
                || name.isEmpty() || description.isEmpty()) {
            System.out.println("Please enter valid zone details.");
            return;
        }

        Zone z = new Zone();
        z.setZoneId(id);
        z.setBuildingId(buildingId);
        z.setZoneName(name);
        z.setFloorNumber(floor);
        z.setDescription(description);

        if (service.updateZone(z)) {
            System.out.println("Zone updated successfully!");
        } else {
            System.out.println("Zone ID not found.");
        }
    }

    private static void deleteZone(
            Scanner scanner, ZoneServiceImpl service) throws SQLException {

        System.out.println("\n===== DELETE ZONE =====");

        System.out.print("Enter Zone ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0) {
            System.out.println("Invalid Zone ID.");
            return;
        }

        System.out.print("Are you sure? (Y/N): ");
        if (!scanner.nextLine().equalsIgnoreCase("Y")) {
            System.out.println("Delete cancelled.");
            return;
        }

        if (service.deleteZone(id)) {
            System.out.println("Zone deleted successfully!");
        } else {
            System.out.println("Zone ID not found.");
        }
    }

    // ==========================================
    // DEVICE MANAGEMENT
    // ==========================================

    private static void showDeviceMenu(Scanner scanner) {

        DeviceServiceImpl service = new DeviceServiceImpl();
        int choice = -1;

        do {
            System.out.println("\n===== DEVICE MANAGEMENT =====");
            System.out.println("1. Add Device");
            System.out.println("2. View All Devices");
            System.out.println("3. Update Device");
            System.out.println("4. Delete Device");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addDevice(scanner, service);
                        break;
                    case 2:
                        viewDevices(service);
                        break;
                    case 3:
                        updateDevice(scanner, service);
                        break;
                    case 4:
                        deleteDevice(scanner, service);
                        break;
                    case 0:
                        System.out.println("Returning to main menu.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter valid numeric values.");
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void addDevice(
            Scanner scanner, DeviceServiceImpl service) throws SQLException {

        Device device = new Device();

        System.out.println("\n===== ADD DEVICE =====");

        System.out.print("Enter Zone ID: ");
        int zoneId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Device Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Serial Number: ");
        String serial = scanner.nextLine().trim();

        System.out.println("1. TEMPERATURE_SENSOR");
        System.out.println("2. POWER_METER");
        System.out.print("Select Device Type: ");
        int typeChoice = Integer.parseInt(scanner.nextLine());

        String type;

        if (typeChoice == 1) {
            type = "TEMPERATURE_SENSOR";
        } else if (typeChoice == 2) {
            type = "POWER_METER";
        } else {
            System.out.println("Invalid device type.");
            return;
        }

        System.out.println("1. ONLINE");
        System.out.println("2. OFFLINE");
        System.out.println("3. MAINTENANCE");
        System.out.print("Select Status: ");
        int statusChoice = Integer.parseInt(scanner.nextLine());

        String status;

        switch (statusChoice) {
            case 1: status = "ONLINE"; break;
            case 2: status = "OFFLINE"; break;
            case 3: status = "MAINTENANCE"; break;
            default:
                System.out.println("Invalid device status.");
                return;
        }

        if (zoneId <= 0 || name.isEmpty() || serial.isEmpty()) {
            System.out.println("Please enter valid device details.");
            return;
        }

        device.setZoneId(zoneId);
        device.setDeviceName(name);
        device.setSerialNumber(serial);
        device.setDeviceType(type);
        device.setStatus(status);
        device.setInstalledAt(LocalDateTime.now());
        device.setLastSeenAt(null);

        if (service.addDevice(device)) {
            System.out.println("Device added successfully!");
        } else {
            System.out.println("Unable to add device.");
        }
    }

    private static void viewDevices(DeviceServiceImpl service)
            throws SQLException {

        System.out.println("\n===== ALL DEVICES =====");

        List<Device> devices = service.getAllDevices();

        if (devices.isEmpty()) {
            System.out.println("No devices found.");
            return;
        }

        for (Device d : devices) {
            System.out.println("\nDevice ID: " + d.getDeviceId());
            System.out.println("Zone ID: " + d.getZoneId());
            System.out.println("Device Name: " + d.getDeviceName());
            System.out.println("Serial Number: " + d.getSerialNumber());
            System.out.println("Device Type: " + d.getDeviceType());
            System.out.println("Status: " + d.getStatus());
            System.out.println("Installed At: " + d.getInstalledAt());
            System.out.println("Last Seen At: " + d.getLastSeenAt());
            System.out.println("----------------------------");
        }
    }

    private static void updateDevice(
            Scanner scanner, DeviceServiceImpl service) throws SQLException {

        System.out.println("\n===== UPDATE DEVICE =====");

        System.out.print("Enter Device ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0) {
            System.out.println("Invalid Device ID.");
            return;
        }

        Device device = null;

        for (Device existing : service.getAllDevices()) {
            if (existing.getDeviceId() == id) {
                device = existing;
                break;
            }
        }

        if (device == null) {
            System.out.println("Device ID not found.");
            return;
        }

        System.out.print("Enter New Zone ID: ");
        int zoneId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter New Device Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter New Serial Number: ");
        String serial = scanner.nextLine().trim();

        System.out.println("1. TEMPERATURE_SENSOR");
        System.out.println("2. POWER_METER");
        System.out.print("Select Device Type: ");
        int typeChoice = Integer.parseInt(scanner.nextLine());

        String type;

        if (typeChoice == 1) {
            type = "TEMPERATURE_SENSOR";
        } else if (typeChoice == 2) {
            type = "POWER_METER";
        } else {
            System.out.println("Invalid device type.");
            return;
        }

        System.out.println("1. ONLINE");
        System.out.println("2. OFFLINE");
        System.out.println("3. MAINTENANCE");
        System.out.print("Select Status: ");
        int statusChoice = Integer.parseInt(scanner.nextLine());

        String status;

        switch (statusChoice) {
            case 1: status = "ONLINE"; break;
            case 2: status = "OFFLINE"; break;
            case 3: status = "MAINTENANCE"; break;
            default:
                System.out.println("Invalid device status.");
                return;
        }

        if (zoneId <= 0 || name.isEmpty() || serial.isEmpty()) {
            System.out.println("Please enter valid device details.");
            return;
        }

        device.setZoneId(zoneId);
        device.setDeviceName(name);
        device.setSerialNumber(serial);
        device.setDeviceType(type);
        device.setStatus(status);

        if (service.updateDevice(device)) {
            System.out.println("Device updated successfully!");
        } else {
            System.out.println("Unable to update device.");
        }
    }

    private static void deleteDevice(
            Scanner scanner, DeviceServiceImpl service) throws SQLException {

        System.out.println("\n===== DELETE DEVICE =====");

        System.out.print("Enter Device ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0) {
            System.out.println("Invalid Device ID.");
            return;
        }

        System.out.print("Are you sure? (Y/N): ");
        if (!scanner.nextLine().equalsIgnoreCase("Y")) {
            System.out.println("Delete cancelled.");
            return;
        }

        if (service.deleteDevice(id)) {
            System.out.println("Device deleted successfully!");
        } else {
            System.out.println("Device ID not found.");
        }
    }

    // ==========================================
    // THRESHOLD RULE MANAGEMENT
    // ==========================================

    private static void showThresholdRuleMenu(Scanner scanner) {

        ThresholdRuleServiceImpl service =
                new ThresholdRuleServiceImpl();

        DeviceThresholdRuleServiceImpl assignmentService =
                new DeviceThresholdRuleServiceImpl();

        int choice = -1;

        do {
            System.out.println("\n===== THRESHOLD RULE MANAGEMENT =====");
            System.out.println("1. Add Threshold Rule");
            System.out.println("2. View All Threshold Rules");
            System.out.println("3. Update Threshold Rule");
            System.out.println("4. Delete Threshold Rule");
            System.out.println("5. Assign Rule to Device");
            System.out.println("6. View Rules Assigned to Device");
            System.out.println("7. Remove Rule from Device");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        addThresholdRule(scanner, service);
                        break;
                    case 2:
                        viewThresholdRules(service);
                        break;
                    case 3:
                        updateThresholdRule(scanner, service);
                        break;
                    case 4:
                        deleteThresholdRule(scanner, service);
                        break;
                    case 5:
                        assignRuleToDevice(scanner, assignmentService);
                        break;
                    case 6:
                        viewAssignedRules(scanner, assignmentService);
                        break;
                    case 7:
                        removeRuleFromDevice(scanner, assignmentService);
                        break;
                    case 0:
                        System.out.println("Returning to main menu.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter valid numeric values.");
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void addThresholdRule(
            Scanner scanner, ThresholdRuleServiceImpl service)
            throws SQLException {

        System.out.println("\n===== ADD THRESHOLD RULE =====");

        ThresholdRule rule = new ThresholdRule();

        System.out.print("Enter Rule Name: ");
        String name = scanner.nextLine().trim();

        String metric = selectMetricType(scanner);
        if (metric == null) return;

        String operator = selectOperator(scanner);
        if (operator == null) return;

        System.out.print("Enter Threshold Value: ");
        BigDecimal value = new BigDecimal(scanner.nextLine());

        System.out.print("Enter Unit (Celsius/kWh): ");
        String unit = scanner.nextLine().trim();

        String severity = selectSeverity(scanner);
        if (severity == null) return;

        System.out.print("Enter Description: ");
        String description = scanner.nextLine().trim();

        if (name.isEmpty() || unit.isEmpty() || description.isEmpty()
                || value.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Please enter valid rule details.");
            return;
        }

        rule.setRuleName(name);
        rule.setMetricType(metric);
        rule.setComparisonOperator(operator);
        rule.setThresholdValue(value);
        rule.setUnit(unit);
        rule.setSeverity(severity);
        rule.setDescription(description);

        if (service.addThresholdRule(rule)) {
            System.out.println("Threshold rule added successfully!");
        } else {
            System.out.println("Unable to add threshold rule.");
        }
    }

    private static String selectMetricType(Scanner scanner) {

        System.out.println("Select Metric Type:");
        System.out.println("1. TEMPERATURE");
        System.out.println("2. ENERGY");
        System.out.print("Enter choice: ");

        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) return "TEMPERATURE";
        if (choice == 2) return "ENERGY";

        System.out.println("Invalid metric type.");
        return null;
    }

    private static String selectOperator(Scanner scanner) {

        System.out.println("Select Comparison Operator:");
        System.out.println("1. >");
        System.out.println("2. <");
        System.out.println("3. >=");
        System.out.println("4. <=");
        System.out.println("5. =");
        System.out.print("Enter choice: ");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1: return ">";
            case 2: return "<";
            case 3: return ">=";
            case 4: return "<=";
            case 5: return "=";
            default:
                System.out.println("Invalid operator.");
                return null;
        }
    }

    private static String selectSeverity(Scanner scanner) {

        System.out.println("Select Severity:");
        System.out.println("1. LOW");
        System.out.println("2. MEDIUM");
        System.out.println("3. HIGH");
        System.out.println("4. CRITICAL");
        System.out.print("Enter choice: ");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1: return "LOW";
            case 2: return "MEDIUM";
            case 3: return "HIGH";
            case 4: return "CRITICAL";
            default:
                System.out.println("Invalid severity.");
                return null;
        }
    }

    private static void viewThresholdRules(
            ThresholdRuleServiceImpl service) throws SQLException {

        System.out.println("\n===== ALL THRESHOLD RULES =====");

        List<ThresholdRule> rules = service.getAllThresholdRules();

        if (rules.isEmpty()) {
            System.out.println("No threshold rules found.");
            return;
        }

        for (ThresholdRule rule : rules) {
            System.out.println("\nRule ID: " + rule.getRuleId());
            System.out.println("Rule Name: " + rule.getRuleName());
            System.out.println("Metric Type: " + rule.getMetricType());
            System.out.println("Operator: " + rule.getComparisonOperator());
            System.out.println("Threshold Value: " + rule.getThresholdValue());
            System.out.println("Unit: " + rule.getUnit());
            System.out.println("Severity: " + rule.getSeverity());
            System.out.println("Description: " + rule.getDescription());
            System.out.println("----------------------------");
        }
    }

    private static void updateThresholdRule(
            Scanner scanner, ThresholdRuleServiceImpl service)
            throws SQLException {

        System.out.println("\n===== UPDATE THRESHOLD RULE =====");

        System.out.print("Enter Rule ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0) {
            System.out.println("Invalid Rule ID.");
            return;
        }

        ThresholdRule rule = null;

        for (ThresholdRule existing : service.getAllThresholdRules()) {
            if (existing.getRuleId() == id) {
                rule = existing;
                break;
            }
        }

        if (rule == null) {
            System.out.println("Rule ID not found.");
            return;
        }

        System.out.print("Enter New Rule Name: ");
        String name = scanner.nextLine().trim();

        String metric = selectMetricType(scanner);
        if (metric == null) return;

        String operator = selectOperator(scanner);
        if (operator == null) return;

        System.out.print("Enter New Threshold Value: ");
        BigDecimal value = new BigDecimal(scanner.nextLine());

        System.out.print("Enter New Unit: ");
        String unit = scanner.nextLine().trim();

        String severity = selectSeverity(scanner);
        if (severity == null) return;

        System.out.print("Enter New Description: ");
        String description = scanner.nextLine().trim();

        if (name.isEmpty() || unit.isEmpty() || description.isEmpty()
                || value.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Please enter valid rule details.");
            return;
        }

        rule.setRuleName(name);
        rule.setMetricType(metric);
        rule.setComparisonOperator(operator);
        rule.setThresholdValue(value);
        rule.setUnit(unit);
        rule.setSeverity(severity);
        rule.setDescription(description);

        if (service.updateThresholdRule(rule)) {
            System.out.println("Threshold rule updated successfully!");
        } else {
            System.out.println("Unable to update threshold rule.");
        }
    }

    private static void deleteThresholdRule(
            Scanner scanner, ThresholdRuleServiceImpl service)
            throws SQLException {

        System.out.println("\n===== DELETE THRESHOLD RULE =====");

        System.out.print("Enter Rule ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0) {
            System.out.println("Invalid Rule ID.");
            return;
        }

        System.out.print("Are you sure? (Y/N): ");
        if (!scanner.nextLine().equalsIgnoreCase("Y")) {
            System.out.println("Delete cancelled.");
            return;
        }

        if (service.deleteThresholdRule(id)) {
            System.out.println("Threshold rule deleted successfully!");
        } else {
            System.out.println("Rule ID not found.");
        }
    }

    private static void assignRuleToDevice(
            Scanner scanner, DeviceThresholdRuleServiceImpl service)
            throws SQLException {

        System.out.println("\n===== ASSIGN RULE TO DEVICE =====");

        System.out.print("Enter Device ID: ");
        int deviceId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Rule ID: ");
        int ruleId = Integer.parseInt(scanner.nextLine());

        if (deviceId <= 0 || ruleId <= 0) {
            System.out.println("Invalid Device ID or Rule ID.");
            return;
        }

        if (service.assignRuleToDevice(deviceId, ruleId)) {
            System.out.println("Rule assigned to device successfully!");
        } else {
            System.out.println("Unable to assign rule. It may already be assigned.");
        }
    }

    private static void viewAssignedRules(
            Scanner scanner, DeviceThresholdRuleServiceImpl service)
            throws SQLException {

        System.out.println("\n===== VIEW ASSIGNED RULES =====");

        System.out.print("Enter Device ID: ");
        int deviceId = Integer.parseInt(scanner.nextLine());

        if (deviceId <= 0) {
            System.out.println("Invalid Device ID.");
            return;
        }

        List<Integer> ruleIds = service.getRulesByDevice(deviceId);

        if (ruleIds.isEmpty()) {
            System.out.println("No rules assigned to this device.");
            return;
        }

        System.out.println("Rules assigned to Device " + deviceId + ":");

        for (Integer ruleId : ruleIds) {
            System.out.println("Rule ID: " + ruleId);
        }
    }

    private static void removeRuleFromDevice(
            Scanner scanner, DeviceThresholdRuleServiceImpl service)
            throws SQLException {

        System.out.println("\n===== REMOVE RULE FROM DEVICE =====");

        System.out.print("Enter Device ID: ");
        int deviceId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Rule ID: ");
        int ruleId = Integer.parseInt(scanner.nextLine());

        if (deviceId <= 0 || ruleId <= 0) {
            System.out.println("Invalid Device ID or Rule ID.");
            return;
        }

        if (service.removeRuleFromDevice(deviceId, ruleId)) {
            System.out.println("Rule removed from device successfully!");
        } else {
            System.out.println("Assignment not found.");
        }
    }

    // ==========================================
    // ALERT MANAGEMENT
    // ==========================================

    private static void showAlertMenu(Scanner scanner) {

        AlertServiceImpl service = new AlertServiceImpl();
        int choice = -1;

        do {
            System.out.println("\n===== ALERT MANAGEMENT =====");
            System.out.println("1. View All Alerts");
            System.out.println("2. Update Alert Status");
            System.out.println("3. Delete Alert");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        viewAlerts(service);
                        break;
                    case 2:
                        updateAlertStatus(scanner, service);
                        break;
                    case 3:
                        deleteAlert(scanner, service);
                        break;
                    case 0:
                        System.out.println("Returning to main menu.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter valid numeric values.");
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void viewAlerts(AlertServiceImpl service)
            throws SQLException {

        System.out.println("\n===== ALL ALERTS =====");

        List<Alert> alerts = service.getAllAlerts();

        if (alerts.isEmpty()) {
            System.out.println("No alerts found.");
            return;
        }

        for (Alert alert : alerts) {
            System.out.println("\nAlert ID: " + alert.getAlertId());
            System.out.println("Device ID: " + alert.getDeviceId());
            System.out.println("Rule ID: " + alert.getRuleId());
            System.out.println("Message: " + alert.getAlertMessage());
            System.out.println("Severity: " + alert.getSeverity());
            System.out.println("Status: " + alert.getStatus());
            System.out.println("Triggered At: " + alert.getTriggeredAt());
            System.out.println("----------------------------");
        }
    }

    private static void updateAlertStatus(
            Scanner scanner, AlertServiceImpl service)
            throws SQLException {

        System.out.println("\n===== UPDATE ALERT STATUS =====");

        System.out.print("Enter Alert ID: ");
        int alertId = Integer.parseInt(scanner.nextLine());

        if (alertId <= 0) {
            System.out.println("Invalid Alert ID.");
            return;
        }

        System.out.println("Select New Status:");
        System.out.println("1. ACTIVE");
        System.out.println("2. ACKNOWLEDGED");
        System.out.println("3. RESOLVED");
        System.out.print("Enter choice: ");

        int statusChoice = Integer.parseInt(scanner.nextLine());

        String status;

        switch (statusChoice) {
            case 1: status = "ACTIVE"; break;
            case 2: status = "ACKNOWLEDGED"; break;
            case 3: status = "RESOLVED"; break;
            default:
                System.out.println("Invalid alert status.");
                return;
        }

        if (service.updateAlertStatus(alertId, status)) {
            System.out.println("Alert status updated successfully!");
        } else {
            System.out.println("Alert ID not found.");
        }
    }

    private static void deleteAlert(
            Scanner scanner, AlertServiceImpl service)
            throws SQLException {

        System.out.println("\n===== DELETE ALERT =====");

        System.out.print("Enter Alert ID: ");
        int alertId = Integer.parseInt(scanner.nextLine());

        if (alertId <= 0) {
            System.out.println("Invalid Alert ID.");
            return;
        }

        System.out.print("Are you sure? (Y/N): ");
        if (!scanner.nextLine().equalsIgnoreCase("Y")) {
            System.out.println("Delete cancelled.");
            return;
        }

        if (service.deleteAlert(alertId)) {
            System.out.println("Alert deleted successfully!");
        } else {
            System.out.println("Alert ID not found.");
        }
    }

    // ==========================================
    // SENSOR READING MANAGEMENT
    // ==========================================

    private static void showSensorReadingMenu(Scanner scanner) {

        try {
            System.out.println("\n===== SENSOR READING SIMULATOR =====");

            System.out.print("Enter Device ID: ");
            int deviceId = Integer.parseInt(scanner.nextLine());

            System.out.println("Select Reading Type:");
            System.out.println("1. TEMPERATURE");
            System.out.println("2. ENERGY");
            System.out.print("Enter choice: ");

            int typeChoice = Integer.parseInt(scanner.nextLine());

            String metricType;
            String unit;

            if (typeChoice == 1) {
                metricType = "TEMPERATURE";
                unit = "Celsius";
            } else if (typeChoice == 2) {
                metricType = "ENERGY";
                unit = "kWh";
            } else {
                System.out.println("Invalid reading type.");
                return;
            }

            System.out.print("Enter Reading Value: ");
            BigDecimal value = new BigDecimal(scanner.nextLine());

            ReadingServiceImpl service = new ReadingServiceImpl();

            boolean saved = service.simulateReading(
                    deviceId, metricType, value, unit);

            if (saved) {
                System.out.println("Sensor reading saved successfully!");
            } else {
                System.out.println("Unable to save sensor reading.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values.");
        } catch (InvalidReadingException e) {
            System.out.println("Reading rejected: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error while saving reading.");
            e.printStackTrace();
        }
    }

    // ==========================================
    // WORK ORDER MANAGEMENT
    // ==========================================

    private static void showWorkOrderMenu(Scanner scanner) {

        WorkOrderServiceImpl service = new WorkOrderServiceImpl();
        int choice = -1;

        do {
            System.out.println("\n===== WORK ORDER MANAGEMENT =====");
            System.out.println("1. Create Work Order");
            System.out.println("2. View All Work Orders");
            System.out.println("3. Assign Technician");
            System.out.println("4. Close Work Order");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        createWorkOrder(scanner, service);
                        break;
                    case 2:
                        viewWorkOrders(service);
                        break;
                    case 3:
                        assignTechnician(scanner, service);
                        break;
                    case 4:
                        closeWorkOrder(scanner, service);
                        break;
                    case 0:
                        System.out.println("Returning to main menu.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter valid numeric values.");
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private static void createWorkOrder(
            Scanner scanner, WorkOrderServiceImpl service)
            throws SQLException {

        System.out.println("\n--- CREATE WORK ORDER ---");

        WorkOrder order = new WorkOrder();

        System.out.print("Enter Device ID: ");
        int deviceId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Work Order Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine().trim();

        System.out.println("Select Priority:");
        System.out.println("1. LOW");
        System.out.println("2. MEDIUM");
        System.out.println("3. HIGH");
        System.out.println("4. URGENT");
        System.out.print("Enter choice: ");

        int priorityChoice = Integer.parseInt(scanner.nextLine());

        String priority;

        switch (priorityChoice) {
            case 1: priority = "LOW"; break;
            case 2: priority = "MEDIUM"; break;
            case 3: priority = "HIGH"; break;
            case 4: priority = "URGENT"; break;
            default:
                System.out.println("Invalid priority.");
                return;
        }

        if (deviceId <= 0 || title.isEmpty() || description.isEmpty()) {
            System.out.println("Please enter valid work order details.");
            return;
        }

        order.setDeviceId(deviceId);
        order.setTitle(title);
        order.setDescription(description);
        order.setPriority(priority);

        if (service.addWorkOrder(order)) {
            System.out.println("Work order created successfully!");
            System.out.println("Initial Status: OPEN");
        } else {
            System.out.println("Unable to create work order.");
        }
    }

    private static void viewWorkOrders(WorkOrderServiceImpl service)
            throws SQLException {

        System.out.println("\n--- ALL WORK ORDERS ---");

        List<WorkOrder> orders = service.getAllWorkOrders();

        if (orders.isEmpty()) {
            System.out.println("No work orders found.");
            return;
        }

        for (WorkOrder order : orders) {
            System.out.println("\nWork Order ID: " + order.getWorkOrderId());
            System.out.println("Device ID: " + order.getDeviceId());
            System.out.println("Title: " + order.getTitle());
            System.out.println("Priority: " + order.getPriority());
            System.out.println("Status: " + order.getStatus());
            System.out.println("Technician ID: " + order.getTechnicianId());
            System.out.println("--------------------------------");
        }
    }

    private static void assignTechnician(
            Scanner scanner, WorkOrderServiceImpl service)
            throws SQLException {

        try {
            System.out.println("\n--- ASSIGN TECHNICIAN ---");

            System.out.print("Enter Work Order ID: ");
            int workOrderId = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Technician ID: ");
            int technicianId = Integer.parseInt(scanner.nextLine());

            boolean assigned =
                    service.assignTechnician(workOrderId, technicianId);

            if (assigned) {
                System.out.println("Technician assigned successfully!");
                System.out.println("Work Order Status: ASSIGNED");
            } else {
                System.out.println("Unable to assign technician.");
            }

        } catch (InvalidWorkOrderStatusException e) {
            System.out.println("Assignment rejected: " + e.getMessage());

        } catch (TechnicianUnavailableException e) {
            System.out.println("Assignment rejected: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Assignment failed: " + e.getMessage());
        }
    }

    private static void closeWorkOrder(
            Scanner scanner, WorkOrderServiceImpl service) {

        try {
            System.out.println("\n--- CLOSE WORK ORDER ---");

            System.out.print("Enter Work Order ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            boolean closed = service.updateWorkOrderStatus(id, "CLOSED");

            if (closed) {
                System.out.println("Work order closed successfully!");
            } else {
                System.out.println("Unable to close work order.");
            }

        } catch (InvalidWorkOrderStatusException e) {
            System.out.println("Status update rejected: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid work order ID.");
        }
    }

    // ==========================================
    // ENERGY CONSUMPTION AND COST
    // ==========================================

    private static void showEnergyReport(Scanner scanner) {

        try {
            System.out.print("Enter date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(scanner.nextLine());

            EnergyServiceImpl service = new EnergyServiceImpl();

            Map<Integer, BigDecimal> consumption =
                    service.getZoneEnergyConsumption(date);

            Map<Integer, BigDecimal> costs =
                    service.getZoneEnergyCost(date);

            System.out.println("\n===== ENERGY CONSUMPTION AND COST =====");

            if (consumption.isEmpty()) {
                System.out.println("No energy readings found for this date.");
                return;
            }

            for (Map.Entry<Integer, BigDecimal> entry
                    : consumption.entrySet()) {

                int zoneId = entry.getKey();

                System.out.println("\nZone ID: " + zoneId);
                System.out.println("Energy Used: "
                        + entry.getValue() + " units");
                System.out.println("Energy Cost: Rs. " + costs.get(zoneId));
                System.out.println("----------------------------------");
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use YYYY-MM-DD format.");
        } catch (SQLException e) {
            System.out.println("Unable to retrieve energy details.");
            e.printStackTrace();
        }
    }

    // ==========================================
    // REPORTS MENU
    // ==========================================

    private static void showReports(Scanner scanner) {

        int choice = -1;

        do {
            System.out.println("\n===== REPORTS MENU =====");
            System.out.println("1. Energy Used Per Zone Per Day");
            System.out.println("2. Devices Currently Offline");
            System.out.println("3. Work Orders Grouped By Status");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        showEnergyReport(scanner);
                        break;
                    case 2:
                        showOfflineDevicesReport();
                        break;
                    case 3:
                        showWorkOrdersByStatusReport();
                        break;
                    case 0:
                        System.out.println("Returning to main menu.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter a valid number.");
            } catch (SQLException e) {
                System.out.println("Unable to generate report: " + e.getMessage());
            }

        } while (choice != 0);
    }

    // R2: OFFLINE DEVICES

    private static void showOfflineDevicesReport()
            throws SQLException {

        System.out.println("\n===== OFFLINE DEVICES REPORT =====");

        DeviceServiceImpl service = new DeviceServiceImpl();

        int updated = service.markOfflineDevices();

        List<Device> devices = service.getAllDevices();

        boolean found = false;

        System.out.println("Newly marked offline: " + updated);

        for (Device device : devices) {

            if ("OFFLINE".equalsIgnoreCase(device.getStatus())) {

                found = true;

                System.out.println("\nDevice ID: " + device.getDeviceId());
                System.out.println("Device Name: " + device.getDeviceName());
                System.out.println("Status: " + device.getStatus());
                System.out.println("----------------------------");
            }
        }

        if (!found) {
            System.out.println("No offline devices found.");
        }
    }

    // R3: WORK ORDERS GROUPED BY STATUS

    private static void showWorkOrdersByStatusReport()
            throws SQLException {

        System.out.println("\n===== WORK ORDERS BY STATUS =====");

        WorkOrderServiceImpl service = new WorkOrderServiceImpl();

        List<WorkOrder> orders = service.getAllWorkOrders();

        String[] statuses = {"OPEN", "ASSIGNED", "CLOSED"};

        for (String status : statuses) {

            System.out.println("\n--- " + status + " WORK ORDERS ---");

            boolean found = false;

            for (WorkOrder order : orders) {

                if (status.equalsIgnoreCase(order.getStatus())) {

                    found = true;

                    System.out.println("Work Order ID: "
                            + order.getWorkOrderId());
                    System.out.println("Device ID: " + order.getDeviceId());
                    System.out.println("Title: " + order.getTitle());
                    System.out.println("Priority: " + order.getPriority());
                    System.out.println("Status: " + order.getStatus());
                    System.out.println("----------------------------");
                }
            }

            if (!found) {
                System.out.println("No work orders in this status.");
            }
        }
    }
}