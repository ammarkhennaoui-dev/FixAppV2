package com.fix.fixappv2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.fix.fixappv2.sensor.SensorData;
import com.fix.fixappv2.sensor.SensorReader;

/**
 * MainActivity
 * Receives real sensor data and displays it
 */
public class MainActivity extends AppCompatActivity implements SensorReader.SensorDataListener {

    private SensorReader sensorReader;
    private TextView sensorDataTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI
        sensorDataTextView = findViewById(R.id.sensor_data_display);

        // Initialize Sensor Reader
        sensorReader = new SensorReader(this, this);

        // Check if accelerometer is available
        if (sensorReader.isAccelerometerAvailable()) {
            sensorDataTextView.setText("Accelerometer available. Starting sensor...");
            sensorReader.startListening();
        } else {
            sensorDataTextView.setText("Accelerometer not available!");
        }
    }

    @Override
    public void onSensorDataReceived(SensorData data) {
        // Update UI with sensor data
        String displayText = String.format(
            "FixApp V2 - PHASE 2 SENSOR LAYER\n\n" +
            "Timestamp: %d\n" +
            "X: %.4f\n" +
            "Y: %.4f\n" +
            "Z: %.4f\n" +
            "Magnitude: %.4f",
            data.getTimestamp(),
            data.getX(),
            data.getY(),
            data.getZ(),
            data.getMagnitude()
        );

        sensorDataTextView.setText(displayText);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorReader.stopListening();
    }

    @Override
    protected void onResume() {
        super.onResume();
        sensorReader.startListening();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        sensorReader.stopListening();
    }
}
