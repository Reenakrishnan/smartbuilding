
package com.smartbuilding.service;

import com.smartbuilding.entity.Building;
import java.sql.SQLException;
import java.util.List;

public interface BuildingService {

    boolean addBuilding(Building building) throws SQLException;

    List<Building> getAllBuildings() throws SQLException;

    boolean updateBuilding(Building building) throws SQLException;

    boolean deleteBuilding(int buildingId) throws SQLException;
}
