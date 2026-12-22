
package com.smartbuilding.entity;

import java.math.BigDecimal;

public class ThresholdRule {

    private int ruleId;
    private String ruleName;
    private String metricType;
    private String comparisonOperator;
    private BigDecimal thresholdValue;
    private String unit;
    private String severity;
    private String description;

    public ThresholdRule() {
    }

    public ThresholdRule(int ruleId, String ruleName,
                         String metricType, String comparisonOperator,
                         BigDecimal thresholdValue, String unit,
                         String severity, String description) {
        this.ruleId = ruleId;
        this.ruleName = ruleName;
        this.metricType = metricType;
        this.comparisonOperator = comparisonOperator;
        this.thresholdValue = thresholdValue;
        this.unit = unit;
        this.severity = severity;
        this.description = description;
    }

    public int getRuleId() {
        return ruleId;
    }

    public void setRuleId(int ruleId) {
        this.ruleId = ruleId;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getMetricType() {
        return metricType;
    }

    public void setMetricType(String metricType) {
        this.metricType = metricType;
    }

    public String getComparisonOperator() {
        return comparisonOperator;
    }

    public void setComparisonOperator(String comparisonOperator) {
        this.comparisonOperator = comparisonOperator;
    }

    public BigDecimal getThresholdValue() {
        return thresholdValue;
    }

    public void setThresholdValue(BigDecimal thresholdValue) {
        this.thresholdValue = thresholdValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Rule ID: " + ruleId
                + "\nRule Name: " + ruleName
                + "\nMetric Type: " + metricType
                + "\nOperator: " + comparisonOperator
                + "\nThreshold Value: " + thresholdValue
                + "\nUnit: " + unit
                + "\nSeverity: " + severity;
    }
}
