package com.fix.fixappv2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import com.fix.fixappv2.ifl.IFLData;
import com.fix.fixappv2.ifl.IFLProcessor;
import com.fix.fixappv2.lbs.LBSData;
import com.fix.fixappv2.lbs.LBSProcessor;
import com.fix.fixappv2.uad.UADData;
import com.fix.fixappv2.uad.UADProcessor;
import com.fix.fixappv2.sensor.SensorData;
import com.fix.fixappv2.sensor.SensorReader;

/**
 * MainActivity
 * Flow: Sensor → IFL → LBS → UAD → Display
 */
public class MainActivity extends AppCompatActivity implements
        SensorReader.SensorDataListener,
        IFLProcessor.IFLDataListener,
        LBSProcessor.LBSDataListener,
        UADProcessor.UADDataListener {

    private SensorReader sensorReader;
    private IFLProcessor iflProcessor;
    private LBSProcessor lbsProcessor;
    private UADProcessor uadProcessor;
    private TextView sensorDataTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI
        sensorDataTextView = findViewById(R.id.sensor_data_display);

        // Initialize UAD Processor
        uadProcessor = new UADProcessor(this);

        // Initialize LBS Processor
        lbsProcessor = new LBSProcessor(lbsData -> uadProcessor.processLBSData(lbsData));

        // Initialize IFL Processor
        iflProcessor = new IFLProcessor(iflData -> lbsProcessor.processIFLData(iflData));

        // Initialize Sensor Reader
        sensorReader = new SensorReader(this, this);

        // Check if accelerometer is available
        if (sensorReader.isAccelerometerAvailable()) {
            sensorDataTextView.setText("FixApp V2 - PHASE 5 UAD\n\nAccelerometer available. Starting sensor...");
            sensorReader.startListening();
        } else {
            sensorDataTextView.setText("Accelerometer not available!");
        }
    }

    @Override
    public void onSensorDataReceived(SensorData data) {
        // Pass sensor data through IFL
        iflProcessor.processSensorData(data);
    }

    @Override
    public void onIFLDataProcessed(IFLData data) {
        // IFL data is automatically passed to LBS
    }

    @Override
    public void onLBSDataProcessed(LBSData data) {
        // LBS data is automatically passed to UAD
    }

    @Override
    public void onUADDataProcessed(UADData data) {
        // Display UAD processed data
        String displayText = String.format(
            "FixApp V2 - PHASE 5 UAD\n\n" +
            "Sensor → IFL → LBS → UAD → DME\n\n" +
            "UAD Data:\n" +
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
