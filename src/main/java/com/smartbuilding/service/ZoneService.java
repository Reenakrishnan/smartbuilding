
package com.smartbuilding.service;

import com.smartbuilding.entity.Zone;
import java.sql.SQLException;
import java.util.List;

public interface ZoneService {
    boolean addZone(Zone zone) throws SQLException;
    List<Zone> getAllZones() throws SQLException;
    boolean updateZone(Zone zone) throws SQLException;
    boolean deleteZone(int zoneId) throws SQLException;
}
