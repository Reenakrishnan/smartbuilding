
package com.smartbuilding.dao;

import com.smartbuilding.entity.Reading;
import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReadingDAO {

    // Add a new sensor reading
    public boolean addReading(Reading reading) throws SQLException {

        String sql = "INSERT INTO reading "
                + "(device_id, metric_type, reading_value, unit, recorded_at) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, reading.getDeviceId());
            ps.setString(2, reading.getMetricType());
            ps.setBigDecimal(3, reading.getReadingValue());
            ps.setString(4, reading.getUnit());
            ps.setTimestamp(5, Timestamp.valueOf(reading.getRecordedAt()));

            return ps.executeUpdate() > 0;
        }
    }

    // Get all sensor readings
    public List<Reading> getAllReadings() throws SQLException {

        List<Reading> readings = new ArrayList<>();
        String sql = "SELECT * FROM reading ORDER BY recorded_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Reading reading = new Reading();

                reading.setReadingId(rs.getLong("reading_id"));
                reading.setDeviceId(rs.getInt("device_id"));
                reading.setMetricType(rs.getString("metric_type"));
                reading.setReadingValue(rs.getBigDecimal("reading_value"));
                reading.setUnit(rs.getString("unit"));

                Timestamp timestamp = rs.getTimestamp("recorded_at");
                if (timestamp != null) {
                    reading.setRecordedAt(timestamp.toLocalDateTime());
                }

                readings.add(reading);
            }
        }

        return readings;
    }

    // Get readings for a particular device
    public List<Reading> getReadingsByDevice(int deviceId)
            throws SQLException {

        List<Reading> readings = new ArrayList<>();

        String sql = "SELECT * FROM reading "
                + "WHERE device_id=? ORDER BY recorded_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deviceId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Reading reading = new Reading();

                    reading.setReadingId(rs.getLong("reading_id"));
                    reading.setDeviceId(rs.getInt("device_id"));
                    reading.setMetricType(rs.getString("metric_type"));
                    reading.setReadingValue(rs.getBigDecimal("reading_value"));
                    reading.setUnit(rs.getString("unit"));

                    Timestamp timestamp = rs.getTimestamp("recorded_at");
                    if (timestamp != null) {
                        reading.setRecordedAt(timestamp.toLocalDateTime());
                    }

                    readings.add(reading);
                }
            }
        }

        return readings;
    }

    // Delete a reading
    public boolean deleteReading(long readingId) throws SQLException {

        String sql = "DELETE FROM reading WHERE reading_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, readingId);

            return ps.executeUpdate() > 0;
        }
    }
}
