
package com.smartbuilding.service;

import java.sql.SQLException;
import java.util.List;

public interface DeviceThresholdRuleService {
    boolean assignRuleToDevice(int deviceId, int ruleId)
            throws SQLException;
    List<Integer> getRulesByDevice(int deviceId) throws SQLException;
    boolean removeRuleFromDevice(int deviceId, int ruleId)
            throws SQLException;
}
