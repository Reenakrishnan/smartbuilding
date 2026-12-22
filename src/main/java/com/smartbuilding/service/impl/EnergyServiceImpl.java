
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.DeviceDAO;
import com.smartbuilding.dao.ReadingDAO;
import com.smartbuilding.entity.Device;
import com.smartbuilding.entity.Reading;
import com.smartbuilding.service.EnergyService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnergyServiceImpl implements EnergyService {

    private static final BigDecimal FIRST_SLAB_LIMIT =
            new BigDecimal("100");

    private static final BigDecimal FIRST_SLAB_RATE =
            new BigDecimal("5");

    private static final BigDecimal SECOND_SLAB_RATE =
            new BigDecimal("8");

    private final DeviceDAO deviceDAO = new DeviceDAO();
    private final ReadingDAO readingDAO = new ReadingDAO();

    @Override
    public Map<Integer, BigDecimal> getZoneEnergyConsumption(LocalDate date)
            throws SQLException {

        Map<Integer, BigDecimal> zoneConsumption = new HashMap<>();

        List<Device> devices = deviceDAO.getAllDevices();
        List<Reading> readings = readingDAO.getAllReadings();

        Map<Integer, Integer> deviceZones = new HashMap<>();

        for (Device device : devices) {
            deviceZones.put(device.getDeviceId(), device.getZoneId());
        }

        for (Reading reading : readings) {

            if (!"ENERGY".equalsIgnoreCase(reading.getMetricType())) {
                continue;
            }

            if (reading.getRecordedAt() == null
                    || !reading.getRecordedAt().toLocalDate().equals(date)) {
                continue;
            }

            Integer zoneId = deviceZones.get(reading.getDeviceId());

            if (zoneId != null) {
                zoneConsumption.merge(
                        zoneId,
                        reading.getReadingValue(),
                        BigDecimal::add
                );
            }
        }

        return zoneConsumption;
    }

    @Override
    public Map<Integer, BigDecimal> getZoneEnergyCost(LocalDate date)
            throws SQLException {

        Map<Integer, BigDecimal> consumption =
                getZoneEnergyConsumption(date);

        Map<Integer, BigDecimal> costs = new HashMap<>();

        for (Map.Entry<Integer, BigDecimal> entry
                : consumption.entrySet()) {

            costs.put(
                    entry.getKey(),
                    calculateEnergyCost(entry.getValue())
            );
        }

        return costs;
    }

    @Override
    public BigDecimal calculateEnergyCost(BigDecimal units) {

        if (units == null || units.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Energy units cannot be negative or null.");
        }

        if (units.compareTo(FIRST_SLAB_LIMIT) <= 0) {
            return units.multiply(FIRST_SLAB_RATE);
        }

        BigDecimal firstSlabCost =
                FIRST_SLAB_LIMIT.multiply(FIRST_SLAB_RATE);

        BigDecimal remainingUnits =
                units.subtract(FIRST_SLAB_LIMIT);

        BigDecimal secondSlabCost =
                remainingUnits.multiply(SECOND_SLAB_RATE);

        return firstSlabCost.add(secondSlabCost);
    }
}
