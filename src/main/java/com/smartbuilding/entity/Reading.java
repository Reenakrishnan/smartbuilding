
package com.smartbuilding.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Reading {

    private long readingId;
    private int deviceId;
    private String metricType;
    private BigDecimal readingValue;
    private String unit;
    private LocalDateTime recordedAt;

    public Reading() {
    }

    public Reading(long readingId, int deviceId,
                   String metricType, BigDecimal readingValue,
                   String unit, LocalDateTime recordedAt) {
        this.readingId = readingId;
        this.deviceId = deviceId;
        this.metricType = metricType;
        this.readingValue = readingValue;
        this.unit = unit;
        this.recordedAt = recordedAt;
    }

    public long getReadingId() {
        return readingId;
    }

    public void setReadingId(long readingId) {
        this.readingId = readingId;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public String getMetricType() {
        return metricType;
    }

    public void setMetricType(String metricType) {
        this.metricType = metricType;
    }

    public BigDecimal getReadingValue() {
        return readingValue;
    }

    public void setReadingValue(BigDecimal readingValue) {
        this.readingValue = readingValue;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    @Override
    public String toString() {
        return "Reading ID: " + readingId
                + "\nDevice ID: " + deviceId
                + "\nMetric Type: " + metricType
                + "\nReading Value: " + readingValue
                + "\nUnit: " + unit
                + "\nRecorded At: " + recordedAt;
    }
}
