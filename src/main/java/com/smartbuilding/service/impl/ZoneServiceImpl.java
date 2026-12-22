
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.ZoneDAO;
import com.smartbuilding.entity.Zone;
import com.smartbuilding.service.ZoneService;
import java.sql.SQLException;
import java.util.List;

public class ZoneServiceImpl implements ZoneService {

    private final ZoneDAO dao = new ZoneDAO();

    @Override
    public boolean addZone(Zone zone) throws SQLException {
        return dao.addZone(zone);
    }

    @Override
    public List<Zone> getAllZones() throws SQLException {
        return dao.getAllZones();
    }

    @Override
    public boolean updateZone(Zone zone) throws SQLException {
        return dao.updateZone(zone);
    }

    @Override
    public boolean deleteZone(int zoneId) throws SQLException {
        return dao.deleteZone(zoneId);
    }
}
