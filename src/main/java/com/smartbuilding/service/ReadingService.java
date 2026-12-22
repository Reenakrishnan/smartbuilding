
package com.smartbuilding.service;

import com.smartbuilding.entity.Reading;
import com.smartbuilding.exception.InvalidReadingException;

import java.sql.SQLException;
import java.util.List;

public interface ReadingService {

    boolean addReading(Reading reading)
            throws SQLException, InvalidReadingException;

    List<Reading> getAllReadings() throws SQLException;

    List<Reading> getReadingsByDevice(int deviceId)
            throws SQLException;

    boolean deleteReading(long readingId) throws SQLException;
}
