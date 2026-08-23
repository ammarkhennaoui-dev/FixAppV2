package com.fix.fixappv2.uad;

/**
 * UADData Model
 * Unified Acceleration Data ready for DME processing
 * 
 * Flow: LBSData → UADProcessor → UADData → DME
 */
public class UADData {

    private long timestamp;      // Time of reading
    private float x;             // X-axis acceleration
    private float y;             // Y-axis acceleration
    private float z;             // Z-axis acceleration
    private float magnitude;     // Magnitude

    // Constructor
    public UADData(long timestamp, float x, float y, float z, float magnitude) {
        this.timestamp = timestamp;
        this.x = x;
        this.y = y;
        this.z = z;
        this.magnitude = magnitude;
    }

    // Getters
    public long getTimestamp() {
        return timestamp;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getZ() {
        return z;
    }

    public float getMagnitude() {
        return magnitude;
    }

    @Override
    public String toString() {
        return String.format(
            "UADData{ts=%d, x=%.4f, y=%.4f, z=%.4f, mag=%.4f}",
            timestamp, x, y, z, magnitude
        );
    }
}
