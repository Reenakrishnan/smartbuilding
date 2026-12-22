
package com.smartbuilding.dao;

import com.smartbuilding.entity.ThresholdRule;
import com.smartbuilding.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ThresholdRuleDAO {

    // Add a threshold rule
    public boolean addThresholdRule(ThresholdRule rule) throws SQLException {

        String sql = "INSERT INTO threshold_rule "
                + "(rule_name, metric_type, comparison_operator, "
                + "threshold_value, unit, severity, description) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, rule.getRuleName());
            ps.setString(2, rule.getMetricType());
            ps.setString(3, rule.getComparisonOperator());
            ps.setBigDecimal(4, rule.getThresholdValue());
            ps.setString(5, rule.getUnit());
            ps.setString(6, rule.getSeverity());
            ps.setString(7, rule.getDescription());

            return ps.executeUpdate() > 0;
        }
    }

    // Get all threshold rules
    public List<ThresholdRule> getAllThresholdRules() throws SQLException {

        List<ThresholdRule> rules = new ArrayList<>();
        String sql = "SELECT * FROM threshold_rule";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ThresholdRule rule = new ThresholdRule();

                rule.setRuleId(rs.getInt("rule_id"));
                rule.setRuleName(rs.getString("rule_name"));
                rule.setMetricType(rs.getString("metric_type"));
                rule.setComparisonOperator(
                        rs.getString("comparison_operator"));
                rule.setThresholdValue(rs.getBigDecimal("threshold_value"));
                rule.setUnit(rs.getString("unit"));
                rule.setSeverity(rs.getString("severity"));
                rule.setDescription(rs.getString("description"));

                rules.add(rule);
            }
        }

        return rules;
    }

    // Update a threshold rule
    public boolean updateThresholdRule(ThresholdRule rule)
            throws SQLException {

        String sql = "UPDATE threshold_rule SET rule_name=?, "
                + "metric_type=?, comparison_operator=?, "
                + "threshold_value=?, unit=?, severity=?, description=? "
                + "WHERE rule_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, rule.getRuleName());
            ps.setString(2, rule.getMetricType());
            ps.setString(3, rule.getComparisonOperator());
            ps.setBigDecimal(4, rule.getThresholdValue());
            ps.setString(5, rule.getUnit());
            ps.setString(6, rule.getSeverity());
            ps.setString(7, rule.getDescription());
            ps.setInt(8, rule.getRuleId());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete a threshold rule
    public boolean deleteThresholdRule(int ruleId) throws SQLException {

        String sql = "DELETE FROM threshold_rule WHERE rule_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ruleId);

            return ps.executeUpdate() > 0;
        }
    }
}
