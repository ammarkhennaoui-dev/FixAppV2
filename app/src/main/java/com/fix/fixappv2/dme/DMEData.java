package com.fix.fixappv2.dme;

/**
 * DMEData Model
 * Deviation Measurement & Estimation Data
 * Calculated deviation values ready for DAC processing
 * 
 * Flow: UADData → DMEProcessor → DMEData → DAC
 */
public class DMEData {

    private long timestamp;           // Time of reading
    private float deviationX;         // Deviation in X-axis
    private float deviationY;         // Deviation in Y-axis
    private float deviationZ;         // Deviation in Z-axis
    private float totalDeviation;     // Total deviation magnitude
    private float confidenceScore;    // Confidence of measurement (0-1)

    // Constructor
    public DMEData(long timestamp, float deviationX, float deviationY, 
                   float deviationZ, float totalDeviation, float confidenceScore) {
        this.timestamp = timestamp;
        this.deviationX = deviationX;
        this.deviationY = deviationY;
        this.deviationZ = deviationZ;
        this.totalDeviation = totalDeviation;
        this.confidenceScore = confidenceScore;
    }

    // Getters
    public long getTimestamp() {
        return timestamp;
    }

    public float getDeviationX() {
        return deviationX;
    }

    public float getDeviationY() {
        return deviationY;
    }

    public float getDeviationZ() {
        return deviationZ;
    }

    public float getTotalDeviation() {
        return totalDeviation;
    }

    public float getConfidenceScore() {
        return confidenceScore;
    }

    @Override
    public String toString() {
        return String.format(
            "DMEData{ts=%d, dx=%.4f, dy=%.4f, dz=%.4f, total=%.4f, conf=%.2f}",
            timestamp, deviationX, deviationY, deviationZ, totalDeviation, confidenceScore
        );
    }
}
