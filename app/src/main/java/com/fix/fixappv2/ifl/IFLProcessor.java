package com.fix.fixappv2.ifl;

import com.fix.fixappv2.sensor.SensorData;

/**
 * IFLProcessor
 * Input Filtering Layer
 * Processes raw sensor data and outputs filtered data ready for LBS
 * 
 * Rule: No change in IFL methodology.
 * 
 * Flow: SensorData → IFLProcessor → IFLData → LBS
 */
public class IFLProcessor {

    private IFLDataListener dataListener;

    // Callback interface
    public interface IFLDataListener {
        void onIFLDataProcessed(IFLData data);
    }

    // Constructor
    public IFLProcessor(IFLDataListener listener) {
        this.dataListener = listener;
    }

    /**
     * Process raw sensor data through IFL
     * 
     * Current IFL methodology:
     * - Pass-through filtering (no modification to raw values)
     * - Maintain precision of original sensor data
     * - Timestamp preservation
     */
    public void processSensorData(SensorData sensorData) {
        if (sensorData == null) {
            return;
        }

        // IFL Processing: Direct pass-through
        // (No modification of values - IFL methodology as established)
        float x = sensorData.getX();
        float y = sensorData.getY();
        float z = sensorData.getZ();
        float magnitude = sensorData.getMagnitude();
        long timestamp = sensorData.getTimestamp();

        // Create filtered data
        IFLData filteredData = new IFLData(timestamp, x, y, z, magnitude);

        // Notify listener
        if (dataListener != null) {
            dataListener.onIFLDataProcessed(filteredData);
        }
    }
}
