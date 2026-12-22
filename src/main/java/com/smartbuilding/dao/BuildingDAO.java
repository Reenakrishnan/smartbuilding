
package com.smartbuilding.dao;

import com.smartbuilding.entity.Building;
import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BuildingDAO {

    // Insert a new building
    public boolean addBuilding(Building building) throws SQLException {

        String sql = "INSERT INTO building "
                + "(building_name, address, city) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, building.getBuildingName());
            ps.setString(2, building.getAddress());
            ps.setString(3, building.getCity());

            return ps.executeUpdate() > 0;
        }
    }

    // Get all buildings
    public List<Building> getAllBuildings() throws SQLException {

        List<Building> buildings = new ArrayList<>();

        String sql = "SELECT * FROM building";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Building building = new Building();

                building.setBuildingId(rs.getInt("building_id"));
                building.setBuildingName(rs.getString("building_name"));
                building.setAddress(rs.getString("address"));
                building.setCity(rs.getString("city"));

                buildings.add(building);
            }
        }

        return buildings;
    }

    // Update building details
    public boolean updateBuilding(Building building) throws SQLException {

        String sql = "UPDATE building SET building_name=?, "
                + "address=?, city=? WHERE building_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, building.getBuildingName());
            ps.setString(2, building.getAddress());
            ps.setString(3, building.getCity());
            ps.setInt(4, building.getBuildingId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete a building
    public boolean deleteBuilding(int buildingId) throws SQLException {

        String sql = "DELETE FROM building WHERE building_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buildingId);

            return ps.executeUpdate() > 0;
        }
    }
}
