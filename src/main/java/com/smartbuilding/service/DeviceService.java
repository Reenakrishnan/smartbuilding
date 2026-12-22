
package com.smartbuilding.service;

import com.smartbuilding.entity.Device;
import java.sql.SQLException;
import java.util.List;

public interface DeviceService {

    boolean addDevice(Device device) throws SQLException;

    List<Device> getAllDevices() throws SQLException;

    boolean updateDevice(Device device) throws SQLException;

    boolean deleteDevice(int deviceId) throws SQLException;

    int markOfflineDevices() throws SQLException;
}
