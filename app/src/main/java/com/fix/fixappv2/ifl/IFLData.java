package com.fix.fixappv2.ifl;

/**
 * IFLData Model
 * Filtered sensor data ready for LBS processing
 * 
 * Flow: SensorData → IFLProcessor → IFLData → LBS
 */
public class IFLData {

    private long timestamp;      // Time of reading
    private float x;             // X-axis (filtered)
    private float y;             // Y-axis (filtered)
    private float z;             // Z-axis (filtered)
    private float magnitude;     // Magnitude (filtered)

    // Constructor
    public IFLData(long timestamp, float x, float y, float z, float magnitude) {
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
            "IFLData{ts=%d, x=%.4f, y=%.4f, z=%.4f, mag=%.4f}",
            timestamp, x, y, z, magnitude
        );
    }
}
