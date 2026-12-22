
package com.smartbuilding.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Map;

public interface EnergyService {

    Map<Integer, BigDecimal> getZoneEnergyConsumption(LocalDate date)
            throws SQLException;

    Map<Integer, BigDecimal> getZoneEnergyCost(LocalDate date)
            throws SQLException;

    BigDecimal calculateEnergyCost(BigDecimal units);
}
