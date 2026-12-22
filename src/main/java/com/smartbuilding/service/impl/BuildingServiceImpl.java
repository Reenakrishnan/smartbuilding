
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.BuildingDAO;
import com.smartbuilding.entity.Building;
import com.smartbuilding.service.BuildingService;
import java.sql.SQLException;
import java.util.List;

public class BuildingServiceImpl implements BuildingService {

    private final BuildingDAO dao = new BuildingDAO();

    @Override
    public boolean addBuilding(Building building) throws SQLException {
        return dao.addBuilding(building);
    }

    @Override
    public List<Building> getAllBuildings() throws SQLException {
        return dao.getAllBuildings();
    }

    @Override
    public boolean updateBuilding(Building building) throws SQLException {
        return dao.updateBuilding(building);
    }

    @Override
    public boolean deleteBuilding(int buildingId) throws SQLException {
        return dao.deleteBuilding(buildingId);
    }
}
