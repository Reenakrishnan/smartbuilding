
package com.smartbuilding.service;

import com.smartbuilding.service.impl.EnergyServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class EnergyServiceTest {

    private EnergyServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new EnergyServiceImpl();
    }

    // TEST 10: Calculate cost for zero units
    @Test
    void testZeroEnergyCost() {
        BigDecimal result =
                service.calculateEnergyCost(new BigDecimal("0"));

        assertEquals(0, result.compareTo(new BigDecimal("0")));
    }

    // TEST 11: Calculate cost below 100 units
    @Test
    void testFirstSlabCost() {
        BigDecimal result =
                service.calculateEnergyCost(new BigDecimal("50"));

        assertEquals(0, result.compareTo(new BigDecimal("250")));
    }

    // TEST 12: Calculate cost for exactly 100 units
    @Test
    void testExactlyHundredUnits() {
        BigDecimal result =
                service.calculateEnergyCost(new BigDecimal("100"));

        assertEquals(0, result.compareTo(new BigDecimal("500")));
    }

    // TEST 13: Calculate cost above 100 units
    @Test
    void testSecondSlabCost() {
        BigDecimal result =
                service.calculateEnergyCost(new BigDecimal("150"));

        assertEquals(0, result.compareTo(new BigDecimal("900")));
    }

    // TEST 14: Reject negative energy units
    @Test
    void testNegativeEnergyUnits() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.calculateEnergyCost(
                        new BigDecimal("-10")
                )
        );
    }

    // TEST 15: Reject null energy units
    @Test
    void testNullEnergyUnits() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.calculateEnergyCost(null)
        );
    }
}
