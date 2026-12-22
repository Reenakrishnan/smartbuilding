
package com.smartbuilding.service.impl;

import com.smartbuilding.dao.ThresholdRuleDAO;
import com.smartbuilding.entity.ThresholdRule;
import com.smartbuilding.service.ThresholdRuleService;

import java.sql.SQLException;
import java.util.List;

public class ThresholdRuleServiceImpl
        implements ThresholdRuleService {

    private final ThresholdRuleDAO dao =
            new ThresholdRuleDAO();

    @Override
    public boolean addThresholdRule(ThresholdRule rule)
            throws SQLException {
        return dao.addThresholdRule(rule);
    }

    @Override
    public List<ThresholdRule> getAllThresholdRules()
            throws SQLException {
        return dao.getAllThresholdRules();
    }

    @Override
    public boolean updateThresholdRule(ThresholdRule rule)
            throws SQLException {
        return dao.updateThresholdRule(rule);
    }

    @Override
    public boolean deleteThresholdRule(int ruleId)
            throws SQLException {
        return dao.deleteThresholdRule(ruleId);
    }
}
