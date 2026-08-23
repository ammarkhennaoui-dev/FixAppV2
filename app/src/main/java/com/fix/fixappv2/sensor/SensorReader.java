package com.fix.fixappv2.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/**
 * SensorReader
 * Manages real Accelerometer sensor
 * 
 * Rule: Real sensor data only. No simulation.
 */
public class SensorReader implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private SensorDataListener dataListener;
    private boolean isListening = false;

    // Callback interface
    public interface SensorDataListener {
        void onSensorDataReceived(SensorData data);
    }

    // Constructor
    public SensorReader(Context context, SensorDataListener listener) {
        this.sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        this.accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        this.dataListener = listener;
    }

    // Start listening
    public void startListening() {
        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
            isListening = true;
        }
    }

    // Stop listening
    public void stopListening() {
        if (isListening) {
            sensorManager.unregisterListener(this);
            isListening = false;
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            long timestamp = System.currentTimeMillis();
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            SensorData data = new SensorData(timestamp, x, y, z);

            if (dataListener != null) {
                dataListener.onSensorDataReceived(data);
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Handle accuracy changes if needed
    }

    // Check if accelerometer is available
    public boolean isAccelerometerAvailable() {
        return accelerometer != null;
    }

    public boolean isListening() {
        return isListening;
    }
}