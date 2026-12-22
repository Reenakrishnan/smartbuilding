
-- =====================================================
-- IOT SMART BUILDING ENERGY AND OCCUPANCY MONITOR
-- REPORT QUERIES
-- =====================================================

USE SmartBuildingDB;


-- =====================================================
-- REPORT 1: ENERGY USED PER ZONE PER DAY
-- =====================================================

SELECT
    b.building_name,
    z.zone_name,
    DATE(r.recorded_at) AS reading_date,
    SUM(r.reading_value) AS total_energy_kwh

FROM `reading` r

JOIN device d
    ON r.device_id = d.device_id

JOIN zone z
    ON d.zone_id = z.zone_id

JOIN building b
    ON z.building_id = b.building_id

WHERE r.metric_type = 'ENERGY'

GROUP BY
    b.building_name,
    z.zone_name,
    DATE(r.recorded_at)

ORDER BY
    reading_date,
    b.building_name,
    z.zone_name;


-- =====================================================
-- REPORT 2: DEVICES CURRENTLY OFFLINE
-- =====================================================

SELECT
    d.device_id,
    d.device_name,
    d.serial_number,
    d.device_type,
    d.status,
    z.zone_name,
    b.building_name,
    d.last_seen_at

FROM device d

JOIN zone z
    ON d.zone_id = z.zone_id

JOIN building b
    ON z.building_id = b.building_id

WHERE
    d.status = 'OFFLINE'
    OR d.last_seen_at IS NULL
    OR d.last_seen_at < DATE_SUB(NOW(), INTERVAL 30 MINUTE)

ORDER BY d.device_name;


-- =====================================================
-- REPORT 3: WORK ORDERS GROUPED BY STATUS
-- =====================================================

SELECT
    status,
    COUNT(*) AS total_work_orders

FROM work_order

GROUP BY status

ORDER BY status;


-- =====================================================
-- ADDITIONAL REPORT: DEVICE AND TECHNICIAN DETAILS
-- =====================================================

SELECT
    w.work_order_id,
    w.title,
    w.priority,
    w.status,
    d.device_name,
    t.technician_name

FROM work_order w

JOIN device d
    ON w.device_id = d.device_id

LEFT JOIN technician t
    ON w.technician_id = t.technician_id

ORDER BY w.created_at DESC;


-- =====================================================
-- CREATE ENERGY CONSUMPTION VIEW
-- =====================================================

CREATE OR REPLACE VIEW vw_zone_energy_consumption AS

SELECT
    b.building_name,
    z.zone_name,
    DATE(r.recorded_at) AS reading_date,
    SUM(r.reading_value) AS total_energy_kwh

FROM `reading` r

JOIN device d
    ON r.device_id = d.device_id

JOIN zone z
    ON d.zone_id = z.zone_id

JOIN building b
    ON z.building_id = b.building_id

WHERE r.metric_type = 'ENERGY'

GROUP BY
    b.building_name,
    z.zone_name,
    DATE(r.recorded_at);


-- =====================================================
-- DISPLAY ENERGY CONSUMPTION VIEW
-- =====================================================

SELECT * FROM vw_zone_energy_consumption;


-- =====================================================
-- REPORT QUERIES COMPLETED
-- =====================================================
