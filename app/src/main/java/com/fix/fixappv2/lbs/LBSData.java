package com.fix.fixappv2.lbs;

/**
 * LBSData Model
 * Unified Acceleration Data ready for UAD processing
 * 
 * Flow: IFLData → LBSProcessor → LBSData → UAD
 */
public class LBSData {

    private long timestamp;      // Time of reading
    private float x;             // X-axis acceleration
    private float y;             // Y-axis acceleration
    private float z;             // Z-axis acceleration
    private float magnitude;     // Magnitude

    // Constructor
    public LBSData(long timestamp, float x, float y, float z, float magnitude) {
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
            "LBSData{ts=%d, x=%.4f, y=%.4f, z=%.4f, mag=%.4f}",
            timestamp, x, y, z, magnitude
        );
    }
}
