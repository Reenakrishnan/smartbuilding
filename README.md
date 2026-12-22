<<<<<<< HEAD
# Smart Building Energy and Occupancy Monitor

## 1. Project Overview

The Smart Building Energy and Occupancy Monitor is a Java-based, console application designed to monitor building devices, sensor readings, energy consumption and maintenance activities.

The application helps facility managers monitor different buildings and zones, identify abnormal sensor readings, generate alerts, manage work orders and calculate energy costs.

## 2. Technologies Used

- Java (JDK 21 or above)
- Maven
- MySQL
- JDBC
- JUnit 5
- Mockito

## 3. Main Features

### Building Management
- Add buildings.
- View all buildings.
- Update building details.
- Delete buildings.

### Zone Management
- Add zones to buildings.
- View, update and delete zones.

### Device Management
- Register monitoring devices.
- View and manage device details.
- Track device status.

### Sensor Reading Management
- Store temperature and energy readings.
- Validate sensor readings.
- Reject physically invalid readings.
- Update device activity information.

### Threshold Rule Management
- Create and manage threshold rules.
- Assign rules to devices.
- Support many-to-many relationships between devices and rules.

### Alert Management
- Generate alerts when readings cross threshold limits.
- View and update alert status.
- Prevent repeated alerts within the configured time interval.

### Work Order Management
- Create maintenance work orders.
- Assign available technicians.
- Close completed work orders.
- Update technician availability.

### Energy Consumption and Cost
- Calculate energy consumption per zone.
- Calculate energy costs using tariff slabs.

### Reports
- Energy used per zone per day.
- Devices currently offline.
- Work orders grouped by status.

## 4. Project Architecture

The project follows a layered architecture.

- **Entity:** Contains the application model classes.
- **DAO:** Handles database operations using JDBC.
- **Service:** Contains business logic and service interfaces.
- **Service Implementation:** Implements business rules and validations.
- **Exception:** Contains custom exception classes.
- **Main:** Contains the console menu and application entry point.
- **Util:** Contains database connection and property utilities.

## 5. Database Design

Database name: `SmartBuildingDB`

The database contains the following tables:

1. building
2. zone
3. device
4. reading
5. threshold_rule
6. alert
7. work_order
8. technician
9. device_threshold_rule

The `device_threshold_rule` table implements the many-to-many relationship between devices and threshold rules.

The database uses primary keys, foreign keys, unique constraints and validation constraints.

An SQL view named `vw_zone_energy_consumption` is used for energy reporting.

## 6. Project Folder Structure

```text
SmartBuildingMonitor/
│
├── database/
│   ├── createtable.sql
│   ├── insertdata.sql
│   └── reports.sql
│
├── src/
│   ├── main/
│   │   ├── java/com/smartbuilding/
│   │   │   ├── dao/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── main/
│   │   │   ├── service/
│   │   │   │   └── impl/
│   │   │   └── util/
│   │   └── resources/
│   │       └── db.properties
│   │
│   └── test/
│       └── java/com/smartbuilding/service/
│
├── ER_Diagram.md
├── README.md
└── pom.xml
```

## 7. Setup Instructions

### Prerequisites

Install:
- JDK 21 or above
- Apache Maven
- MySQL Server
- MySQL Workbench (optional)

### Step 1: Create the Database

Open MySQL Workbench and execute the SQL files in this order:

1. `database/createtable.sql`
2. `database/insertdata.sql`
3. `database/reports.sql`

### Step 2: Configure Database Connection

Open:

`src/main/resources/db.properties`

Configure the MySQL URL, username and password according to your local MySQL installation.

Do not share your database password publicly.

### Step 3: Compile the Project

Open a terminal in the project directory and execute:

```bash
mvn clean compile
```

### Step 4: Run Unit Tests

```bash
mvn test
```

### Step 5: Run the Application

```bash
mvn exec:java
```

## 8. Testing

The project includes JUnit 5 and Mockito-based unit tests.

Test classes include:

- EnergyServiceTest
- ReadingServiceTest
- WorkOrderServiceTest

The project has previously completed 22 unit tests successfully with zero failures and zero errors.

## 9. Expected Application Menu

```text
SMART BUILDING MONITOR

1. Building Management
2. Zone Management
3. Device Management
4. Sensor Reading Management
5. Threshold Rule Management
6. Alert Management
7. Work Order Management
8. Energy Consumption and Cost
9. Reports
0. Exit
```

## 10. Future Enhancements

- Add a graphical dashboard.
- Integrate real IoT sensors.
- Add occupancy monitoring.
- Provide automated maintenance notifications.
- Generate downloadable energy reports.

## 11. Conclusion

The Smart Building Energy and Occupancy Monitor provides a database-backed solution for managing building devices, sensor readings, alerts, maintenance work orders and energy consumption.

The project demonstrates Java programming, object-oriented design, JDBC database connectivity, SQL operations, exception handling, transaction management and unit testing.
=======
# smartbuilding
>>>>>>> 12cf8d5ac725a09834079c7019b6d1dcd65f0aa7
