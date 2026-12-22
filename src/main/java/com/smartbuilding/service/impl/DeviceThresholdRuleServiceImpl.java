
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.DeviceThresholdRuleDAO;
import com.smartbuilding.service.DeviceThresholdRuleService;
import java.sql.SQLException;
import java.util.List;

public class DeviceThresholdRuleServiceImpl
        implements DeviceThresholdRuleService {

    private final DeviceThresholdRuleDAO dao =
            new DeviceThresholdRuleDAO();

    @Override
    public boolean assignRuleToDevice(int deviceId, int ruleId)
            throws SQLException {
        return dao.assignRuleToDevice(deviceId, ruleId);
    }

    @Override
    public List<Integer> getRulesByDevice(int deviceId)
            throws SQLException {
        return dao.getRulesByDevice(deviceId);
    }

    @Override
    public boolean removeRuleFromDevice(int deviceId, int ruleId)
            throws SQLException {
        return dao.removeRuleFromDevice(deviceId, ruleId);
    }
}
