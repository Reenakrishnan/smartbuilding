
package com.smartbuilding.dao;

import com.smartbuilding.entity.Device;
import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeviceDAO {

    // Add a new device
    public boolean addDevice(Device device) throws SQLException {

        String sql = "INSERT INTO device "
                + "(zone_id, device_name, serial_number, device_type, "
                + "status, installed_at, last_seen_at) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, device.getZoneId());
            ps.setString(2, device.getDeviceName());
            ps.setString(3, device.getSerialNumber());
            ps.setString(4, device.getDeviceType());
            ps.setString(5, device.getStatus());
            ps.setTimestamp(6, Timestamp.valueOf(device.getInstalledAt()));

            if (device.getLastSeenAt() == null) {
                ps.setNull(7, Types.TIMESTAMP);
            } else {
                ps.setTimestamp(7, Timestamp.valueOf(device.getLastSeenAt()));
            }

            return ps.executeUpdate() > 0;
        }
    }

    // Get all devices
    public List<Device> getAllDevices() throws SQLException {

        List<Device> devices = new ArrayList<>();
        String sql = "SELECT * FROM device";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Device device = new Device();

                device.setDeviceId(rs.getInt("device_id"));
                device.setZoneId(rs.getInt("zone_id"));
                device.setDeviceName(rs.getString("device_name"));
                device.setSerialNumber(rs.getString("serial_number"));
                device.setDeviceType(rs.getString("device_type"));
                device.setStatus(rs.getString("status"));

                Timestamp installed = rs.getTimestamp("installed_at");
                if (installed != null) {
                    device.setInstalledAt(installed.toLocalDateTime());
                }

                Timestamp lastSeen = rs.getTimestamp("last_seen_at");
                if (lastSeen != null) {
                    device.setLastSeenAt(lastSeen.toLocalDateTime());
                }

                devices.add(device);
            }
        }

        return devices;
    }

    // Update device details
    public boolean updateDevice(Device device) throws SQLException {

        String sql = "UPDATE device SET zone_id=?, device_name=?, "
                + "serial_number=?, device_type=?, status=?, "
                + "installed_at=?, last_seen_at=? WHERE device_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, device.getZoneId());
            ps.setString(2, device.getDeviceName());
            ps.setString(3, device.getSerialNumber());
            ps.setString(4, device.getDeviceType());
            ps.setString(5, device.getStatus());

            if (device.getInstalledAt() == null) {
                ps.setNull(6, Types.TIMESTAMP);
            } else {
                ps.setTimestamp(6, Timestamp.valueOf(device.getInstalledAt()));
            }

            if (device.getLastSeenAt() == null) {
                ps.setNull(7, Types.TIMESTAMP);
            } else {
                ps.setTimestamp(7, Timestamp.valueOf(device.getLastSeenAt()));
            }

            ps.setInt(8, device.getDeviceId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete a device
    public boolean deleteDevice(int deviceId) throws SQLException {

        String sql = "DELETE FROM device WHERE device_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deviceId);

            return ps.executeUpdate() > 0;
        }
    }
}
