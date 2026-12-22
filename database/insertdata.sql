
-- =====================================================
-- IOT SMART BUILDING ENERGY AND OCCUPANCY MONITOR
-- SAMPLE DATA INSERTION
-- =====================================================

USE SmartBuildingDB;

START TRANSACTION;


-- =====================================================
-- 1. BUILDING TABLE
-- =====================================================

INSERT INTO building
(building_id, building_name, address, city)
VALUES
(1, 'Main Office', 'Anna Salai', 'Chennai'),
(2, 'Research Block', 'OMR Road', 'Chennai'),
(3, 'Training Centre', 'Gandhi Road', 'Coimbatore'),
(4, 'IT Block', 'Avinashi Road', 'Coimbatore'),
(5, 'Administration Block', 'MG Road', 'Bengaluru');


-- =====================================================
-- 2. ZONE TABLE
-- =====================================================

INSERT INTO zone
(zone_id, building_id, zone_name, floor_number, description)
VALUES
(1, 1, 'Conference Room', 1, 'Meeting and conference area'),
(2, 1, 'Server Room', 2, 'Computer server area'),
(3, 2, 'Laboratory', 1, 'Research laboratory'),
(4, 2, 'Office Area', 2, 'Employee working area'),
(5, 3, 'Classroom', 1, 'Training classroom'),
(6, 3, 'Computer Lab', 2, 'Computer training laboratory'),
(7, 4, 'Development Area', 1, 'Software development area'),
(8, 4, 'Data Centre', 2, 'Data storage area'),
(9, 5, 'Reception', 1, 'Visitor reception area'),
(10, 5, 'Manager Cabin', 2, 'Management office');


-- =====================================================
-- 3. DEVICE TABLE
-- =====================================================

INSERT INTO device
(device_id, zone_id, device_name, serial_number,
 device_type, status, last_seen_at)
VALUES
(1, 1, 'Conference Temperature Sensor', 'TEMP001',
 'TEMPERATURE_SENSOR', 'ONLINE', CURRENT_TIMESTAMP),

(2, 2, 'Server Room Temperature Sensor', 'TEMP002',
 'TEMPERATURE_SENSOR', 'ONLINE', CURRENT_TIMESTAMP),

(3, 3, 'Laboratory Temperature Sensor', 'TEMP003',
 'TEMPERATURE_SENSOR', 'ONLINE', CURRENT_TIMESTAMP),

(4, 4, 'Office Power Meter', 'POWER001',
 'POWER_METER', 'ONLINE', CURRENT_TIMESTAMP),

(5, 5, 'Classroom Power Meter', 'POWER002',
 'POWER_METER', 'ONLINE', CURRENT_TIMESTAMP),

(6, 6, 'Computer Lab Temperature Sensor', 'TEMP004',
 'TEMPERATURE_SENSOR', 'OFFLINE',
 DATE_SUB(CURRENT_TIMESTAMP, INTERVAL 45 MINUTE)),

(7, 7, 'Development Area Power Meter', 'POWER003',
 'POWER_METER', 'ONLINE', CURRENT_TIMESTAMP),

(8, 8, 'Data Centre Temperature Sensor', 'TEMP005',
 'TEMPERATURE_SENSOR', 'ONLINE', CURRENT_TIMESTAMP),

(9, 9, 'Reception Temperature Sensor', 'TEMP006',
 'TEMPERATURE_SENSOR', 'ONLINE', CURRENT_TIMESTAMP),

(10, 10, 'Manager Cabin Power Meter', 'POWER004',
 'POWER_METER', 'MAINTENANCE', CURRENT_TIMESTAMP);


-- =====================================================
-- 4. TECHNICIAN TABLE
-- =====================================================

INSERT INTO technician
(technician_id, technician_name, email, phone, availability)
VALUES
(1, 'Arun Kumar', 'arun@smartbuilding.com',
 '9876543210', 'AVAILABLE'),

(2, 'Priya Sharma', 'priya@smartbuilding.com',
 '9876543211', 'AVAILABLE'),

(3, 'Karthik Raj', 'karthik@smartbuilding.com',
 '9876543212', 'BUSY'),

(4, 'Divya Mohan', 'divya@smartbuilding.com',
 '9876543213', 'AVAILABLE'),

(5, 'Suresh Babu', 'suresh@smartbuilding.com',
 '9876543214', 'UNAVAILABLE');


-- =====================================================
-- 5. THRESHOLD RULE TABLE
-- =====================================================

INSERT INTO threshold_rule
(rule_id, rule_name, metric_type, comparison_operator,
 threshold_value, unit, severity, description)
VALUES
(1, 'High Temperature Alert', 'TEMPERATURE',
 '>', 40.00, 'Celsius', 'HIGH',
 'Alert when temperature exceeds 40 Celsius'),

(2, 'Low Temperature Alert', 'TEMPERATURE',
 '<', 10.00, 'Celsius', 'MEDIUM',
 'Alert when temperature falls below 10 Celsius'),

(3, 'High Energy Alert', 'ENERGY',
 '>', 100.00, 'kWh', 'CRITICAL',
 'Alert when energy consumption exceeds 100 kWh'),

(4, 'Medium Energy Alert', 'ENERGY',
 '>', 75.00, 'kWh', 'HIGH',
 'Alert when energy consumption exceeds 75 kWh'),

(5, 'Temperature Warning', 'TEMPERATURE',
 '>=', 35.00, 'Celsius', 'MEDIUM',
 'Warning when temperature reaches 35 Celsius');


-- =====================================================
-- 6. DEVICE_THRESHOLD_RULE TABLE
-- JUNCTION TABLE
-- =====================================================

INSERT INTO device_threshold_rule
(device_id, rule_id)
VALUES
(1, 1),
(1, 5),
(2, 1),
(2, 2),
(3, 1),
(3, 5),
(4, 3),
(4, 4),
(5, 3),
(7, 4),
(8, 1),
(8, 5),
(9, 1),
(10, 3);


-- =====================================================
-- 7. READING TABLE
-- Stores at least 15 sensor readings
-- =====================================================

INSERT INTO `reading`
(reading_id, device_id, metric_type,
 reading_value, unit, recorded_at)
VALUES
(1, 1, 'TEMPERATURE', 28.50, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 3 HOUR)),

(2, 1, 'TEMPERATURE', 30.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 2 HOUR)),

(3, 1, 'TEMPERATURE', 42.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 1 HOUR)),

(4, 2, 'TEMPERATURE', 38.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 3 HOUR)),

(5, 2, 'TEMPERATURE', 41.50, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 2 HOUR)),

(6, 3, 'TEMPERATURE', 25.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 2 HOUR)),

(7, 3, 'TEMPERATURE', 36.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 1 HOUR)),

(8, 4, 'ENERGY', 65.00, 'kWh',
 DATE_SUB(NOW(), INTERVAL 3 HOUR)),

(9, 4, 'ENERGY', 82.00, 'kWh',
 DATE_SUB(NOW(), INTERVAL 2 HOUR)),

(10, 5, 'ENERGY', 55.00, 'kWh',
 DATE_SUB(NOW(), INTERVAL 3 HOUR)),

(11, 5, 'ENERGY', 78.00, 'kWh',
 DATE_SUB(NOW(), INTERVAL 1 HOUR)),

(12, 7, 'ENERGY', 95.00, 'kWh',
 DATE_SUB(NOW(), INTERVAL 2 HOUR)),

(13, 8, 'TEMPERATURE', 39.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 2 HOUR)),

(14, 8, 'TEMPERATURE', 43.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 1 HOUR)),

(15, 9, 'TEMPERATURE', 27.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 2 HOUR)),

(16, 9, 'TEMPERATURE', 29.00, 'Celsius',
 DATE_SUB(NOW(), INTERVAL 1 HOUR)),

(17, 10, 'ENERGY', 110.00, 'kWh',
 DATE_SUB(NOW(), INTERVAL 1 HOUR)),

(18, 4, 'ENERGY', 72.00, 'kWh',
 NOW()),

(19, 1, 'TEMPERATURE', 32.00, 'Celsius',
 NOW()),

(20, 7, 'ENERGY', 88.00, 'kWh',
 NOW());


-- =====================================================
-- 8. ALERT TABLE
-- =====================================================

INSERT INTO alert
(alert_id, device_id, rule_id, alert_message,
 severity, status, triggered_at)
VALUES
(1, 1, 1, 'Conference room temperature is too high',
 'HIGH', 'ACTIVE', NOW()),

(2, 2, 1, 'Server room temperature exceeded limit',
 'HIGH', 'ACKNOWLEDGED', NOW()),

(3, 4, 4, 'Office energy consumption is high',
 'HIGH', 'ACTIVE', NOW()),

(4, 8, 1, 'Data centre temperature exceeded limit',
 'HIGH', 'ACTIVE', NOW()),

(5, 10, 3, 'Manager cabin energy consumption is critical',
 'CRITICAL', 'RESOLVED', NOW());


-- =====================================================
-- 9. WORK_ORDER TABLE
-- =====================================================

INSERT INTO work_order
(work_order_id, device_id, technician_id,
 title, description, priority, status,
 assigned_at, closed_at)
VALUES
(1, 6, NULL,
 'Check offline temperature sensor',
 'Device has not sent readings for more than 30 minutes',
 'HIGH', 'OPEN', NULL, NULL),

(2, 10, 1,
 'Inspect manager cabin power meter',
 'Power meter requires maintenance inspection',
 'HIGH', 'ASSIGNED', NOW(), NULL),

(3, 2, 2,
 'Check server room sensor',
 'Inspect temperature sensor readings',
 'MEDIUM', 'ASSIGNED', NOW(), NULL),

(4, 4, 3,
 'Inspect office power meter',
 'Check power meter operation',
 'LOW', 'CLOSED', NOW(),
 DATE_SUB(NOW(), INTERVAL 1 HOUR)),

(5, 8, 4,
 'Inspect data centre sensor',
 'Check high temperature readings',
 'URGENT', 'ASSIGNED', NOW(), NULL);


-- =====================================================
-- COMMIT ALL INSERTIONS
-- =====================================================

COMMIT;


-- =====================================================
-- VERIFY INSERTED RECORDS
-- =====================================================

SELECT * FROM building;
SELECT * FROM zone;
SELECT * FROM device;
SELECT * FROM technician;
SELECT * FROM threshold_rule;
SELECT * FROM device_threshold_rule;
SELECT * FROM `reading`;
SELECT * FROM alert;
SELECT * FROM work_order;


-- =====================================================
-- SAMPLE DATA INSERTION COMPLETED
-- =====================================================


-- verify the inserted records

USE SmartBuildingDB;

SELECT 'Building' AS table_name, COUNT(*) AS total FROM building
UNION ALL
SELECT 'Zone', COUNT(*) FROM zone
UNION ALL
SELECT 'Device', COUNT(*) FROM device
UNION ALL
SELECT 'Technician', COUNT(*) FROM technician
UNION ALL
SELECT 'Threshold Rule', COUNT(*) FROM threshold_rule
UNION ALL
SELECT 'Device Threshold Rule', COUNT(*) FROM device_threshold_rule
UNION ALL
SELECT 'Reading', COUNT(*) FROM `reading`
UNION ALL
SELECT 'Alert', COUNT(*) FROM alert
UNION ALL
SELECT 'Work Order', COUNT(*) FROM work_order;
