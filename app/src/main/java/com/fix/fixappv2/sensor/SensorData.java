package com.fix.fixappv2.sensor;

/**
 * SensorData Model
 * Represents raw sensor data from Accelerometer
 * 
 * Flow: Accelerometer → SensorData → IFL
 */
public class SensorData {

    private long timestamp;      // Time of reading
    private float x;             // X-axis acceleration
    private float y;             // Y-axis acceleration
    private float z;             // Z-axis acceleration
    private float magnitude;     // √(x² + y² + z²)

    // Constructor
    public SensorData(long timestamp, float x, float y, float z) {
        this.timestamp = timestamp;
        this.x = x;
        this.y = y;
        this.z = z;
        this.magnitude = calculateMagnitude(x, y, z);
    }

    // Calculate magnitude
    private float calculateMagnitude(float x, float y, float z) {
        return (float) Math.sqrt(x * x + y * y + z * z);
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
            "SensorData{ts=%d, x=%.4f, y=%.4f, z=%.4f, mag=%.4f}",
            timestamp, x, y, z, magnitude
        );
    }
}