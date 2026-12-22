
package com.smartbuilding.service;

import com.smartbuilding.dao.DeviceDAO;
import com.smartbuilding.dao.ReadingDAO;
import com.smartbuilding.dao.ThresholdRuleDAO;
import com.smartbuilding.dao.DeviceThresholdRuleDAO;
import com.smartbuilding.entity.Reading;
import com.smartbuilding.exception.InvalidReadingException;
import com.smartbuilding.service.impl.AlertServiceImpl;
import com.smartbuilding.service.impl.ReadingServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReadingServiceTest {

    @Mock
    ReadingDAO dao;

    @Mock
    DeviceDAO deviceDAO;

    @Mock
    ThresholdRuleDAO ruleDAO;

    @Mock
    DeviceThresholdRuleDAO deviceRuleDAO;

    @Mock
    AlertServiceImpl alertService;

    ReadingServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new ReadingServiceImpl(
                dao, deviceDAO, ruleDAO, deviceRuleDAO, alertService
        );
    }

    // TEST 1: Add valid reading
    @Test
    void testAddValidReading() throws Exception {
        Reading reading = new Reading();
        reading.setDeviceId(1);
        reading.setMetricType("TEMPERATURE");
        reading.setReadingValue(new BigDecimal("25"));
        reading.setUnit("C");

        when(dao.addReading(reading)).thenReturn(true);
        when(deviceDAO.getAllDevices()).thenReturn(new ArrayList<>());
        when(deviceRuleDAO.getRulesByDevice(1)).thenReturn(new ArrayList<>());
        when(ruleDAO.getAllThresholdRules()).thenReturn(new ArrayList<>());

        boolean result = service.addReading(reading);

        assertTrue(result);
        verify(dao, times(1)).addReading(reading);
    }

    // TEST 2: Reject invalid temperature
    @Test
    void testAddInvalidTemperature() throws Exception {
        Reading reading = new Reading();
        reading.setDeviceId(1);
        reading.setMetricType("TEMPERATURE");
        reading.setReadingValue(new BigDecimal("150"));
        reading.setUnit("C");

        assertThrows(
                InvalidReadingException.class,
                () -> service.addReading(reading)
        );

        verify(dao, never()).addReading(reading);
    }

    // TEST 3: Reject negative energy
    @Test
    void testAddNegativeEnergy() throws Exception {
        Reading reading = new Reading();
        reading.setDeviceId(1);
        reading.setMetricType("ENERGY");
        reading.setReadingValue(new BigDecimal("-10"));
        reading.setUnit("kWh");

        assertThrows(
                InvalidReadingException.class,
                () -> service.addReading(reading)
        );

        verify(dao, never()).addReading(reading);
    }

    // TEST 4: Get all readings
    @Test
    void testGetAllReadings() throws SQLException {
        List<Reading> readings = new ArrayList<>();

        when(dao.getAllReadings()).thenReturn(readings);

        List<Reading> result = service.getAllReadings();

        assertEquals(readings, result);
        verify(dao, times(1)).getAllReadings();
    }

    // TEST 5: Get readings by device
    @Test
    void testGetReadingsByDevice() throws SQLException {
        int deviceId = 1;
        List<Reading> readings = new ArrayList<>();

        when(dao.getReadingsByDevice(deviceId)).thenReturn(readings);

        List<Reading> result = service.getReadingsByDevice(deviceId);

        assertEquals(readings, result);
        verify(dao, times(1)).getReadingsByDevice(deviceId);
    }

    // TEST 6: Delete reading
    @Test
    void testDeleteReading() throws SQLException {
        long readingId = 101;

        when(dao.deleteReading(readingId)).thenReturn(true);

        boolean result = service.deleteReading(readingId);

        assertTrue(result);
        verify(dao, times(1)).deleteReading(readingId);
    }

    // TEST 7: Reject null reading
    @Test
    void testAddNullReading() throws Exception {
        assertThrows(
                InvalidReadingException.class,
                () -> service.addReading(null)
        );

        verify(dao, never()).addReading(any());
    }

    // TEST 8: Reject reading with null value
    @Test
    void testAddReadingWithNullValue() throws Exception {
        Reading reading = new Reading();
        reading.setDeviceId(1);
        reading.setMetricType("TEMPERATURE");
        reading.setReadingValue(null);

        assertThrows(
                InvalidReadingException.class,
                () -> service.addReading(reading)
        );

        verify(dao, never()).addReading(any());
    }

    // TEST 9: Reject unsupported metric
    @Test
    void testAddUnsupportedMetric() throws Exception {
        Reading reading = new Reading();
        reading.setDeviceId(1);
        reading.setMetricType("HUMIDITY");
        reading.setReadingValue(new BigDecimal("50"));

        assertThrows(
                InvalidReadingException.class,
                () -> service.addReading(reading)
        );

        verify(dao, never()).addReading(any());
    }
}
