
package com.smartbuilding.dao;

import com.smartbuilding.entity.Zone;
import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ZoneDAO {

    // Insert a new zone
    public boolean addZone(Zone zone) throws SQLException {

        String sql = "INSERT INTO zone "
                + "(building_id, zone_name, floor_number, description) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, zone.getBuildingId());
            ps.setString(2, zone.getZoneName());
            ps.setInt(3, zone.getFloorNumber());
            ps.setString(4, zone.getDescription());

            return ps.executeUpdate() > 0;
        }
    }

    // Get all zones
    public List<Zone> getAllZones() throws SQLException {

        List<Zone> zones = new ArrayList<>();

        String sql = "SELECT * FROM zone";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Zone zone = new Zone();

                zone.setZoneId(rs.getInt("zone_id"));
                zone.setBuildingId(rs.getInt("building_id"));
                zone.setZoneName(rs.getString("zone_name"));
                zone.setFloorNumber(rs.getInt("floor_number"));
                zone.setDescription(rs.getString("description"));

                zones.add(zone);
            }
        }

        return zones;
    }

    // Update zone details
    public boolean updateZone(Zone zone) throws SQLException {

        String sql = "UPDATE zone SET building_id=?, zone_name=?, "
                + "floor_number=?, description=? WHERE zone_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, zone.getBuildingId());
            ps.setString(2, zone.getZoneName());
            ps.setInt(3, zone.getFloorNumber());
            ps.setString(4, zone.getDescription());
            ps.setInt(5, zone.getZoneId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete a zone
    public boolean deleteZone(int zoneId) throws SQLException {

        String sql = "DELETE FROM zone WHERE zone_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, zoneId);

            return ps.executeUpdate() > 0;
        }
    }
}

