
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.DeviceDAO;
import com.smartbuilding.entity.Device;
import com.smartbuilding.service.DeviceService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class DeviceServiceImpl implements DeviceService {

    private final DeviceDAO dao = new DeviceDAO();

    @Override
    public boolean addDevice(Device device) throws SQLException {
        return dao.addDevice(device);
    }

    @Override
    public List<Device> getAllDevices() throws SQLException {
        return dao.getAllDevices();
    }

    @Override
    public boolean updateDevice(Device device) throws SQLException {
        return dao.updateDevice(device);
    }

    @Override
    public boolean deleteDevice(int deviceId) throws SQLException {
        return dao.deleteDevice(deviceId);
    }

    @Override
    public int markOfflineDevices() throws SQLException {

        List<Device> devices = dao.getAllDevices();

        LocalDateTime cutoff = LocalDateTime.now().minusMinutes(30);

        int count = 0;

        for (Device device : devices) {

            LocalDateTime lastSeen = device.getLastSeenAt();

            if (lastSeen == null) {
                lastSeen = device.getInstalledAt();
            }

            if (lastSeen != null
                    && lastSeen.isBefore(cutoff)
                    && !"OFFLINE".equalsIgnoreCase(device.getStatus())) {

                device.setStatus("OFFLINE");

                if (dao.updateDevice(device)) {
                    count++;
                }
            }
        }

        return count;
    }
}
