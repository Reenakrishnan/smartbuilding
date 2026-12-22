
package com.smartbuilding.service;

import com.smartbuilding.entity.ThresholdRule;

import java.sql.SQLException;
import java.util.List;

public interface ThresholdRuleService {

    boolean addThresholdRule(ThresholdRule rule)
            throws SQLException;

    List<ThresholdRule> getAllThresholdRules()
            throws SQLException;

    boolean updateThresholdRule(ThresholdRule rule)
            throws SQLException;

    boolean deleteThresholdRule(int ruleId)
            throws SQLException;
}
