package com.fix.fixappv2.dme;

import com.fix.fixappv2.uad.UADData;

import java.util.LinkedList;
import java.util.Queue;

/**
 * DMEProcessor
 * Deviation Measurement & Estimation Layer
 * Processes UAD data and calculates deviation measurements
 * 
 * Methodology:
 * - Maintains a sliding window of measurements
 * - Calculates deviation from baseline/reference
 * - Estimates confidence score based on consistency
 * 
 * Flow: UADData → DMEProcessor → DMEData → DAC
 */
public class DMEProcessor {

    private static final int WINDOW_SIZE = 10;  // Sliding window for baseline
    private static final float REFERENCE_MAGNITUDE = 9.8f;  // Standard gravity (m/s²)

    private Queue<Float> magnitudeWindow;
    private UADData lastData;
    private float baselineMagnitude;
    private DMEDataListener dataListener;

    // Callback interface
    public interface DMEDataListener {
        void onDMEDataProcessed(DMEData data);
    }

    // Constructor
    public DMEProcessor(DMEDataListener listener) {
        this.dataListener = listener;
        this.magnitudeWindow = new LinkedList<>();
        this.baselineMagnitude = REFERENCE_MAGNITUDE;
    }

    /**
     * Process UAD data through DME
     * Calculate deviation measurements and confidence
     */
    public void processUADData(UADData uadData) {
        if (uadData == null) {
            return;
        }

        this.lastData = uadData;

        // Update sliding window
        magnitudeWindow.add(uadData.getMagnitude());
        if (magnitudeWindow.size() > WINDOW_SIZE) {
            magnitudeWindow.poll();
        }

        // Calculate baseline from window
        updateBaseline();

        // Calculate deviations
        float deviationX = calculateDeviation(uadData.getX());
        float deviationY = calculateDeviation(uadData.getY());
        float deviationZ = calculateDeviation(uadData.getZ());
        float totalDeviation = calculateTotalDeviation(uadData.getMagnitude());

        // Calculate confidence score
        float confidenceScore = calculateConfidenceScore();

        // Create DME data
        DMEData dmeData = new DMEData(
            uadData.getTimestamp(),
            deviationX,
            deviationY,
            deviationZ,
            totalDeviation,
            confidenceScore
        );

        // Notify listener
        if (dataListener != null) {
            dataListener.onDMEDataProcessed(dmeData);
        }
    }

    /**
     * Update baseline from sliding window average
     */
    private void updateBaseline() {
        if (!magnitudeWindow.isEmpty()) {
            float sum = 0;
            for (Float magnitude : magnitudeWindow) {
                sum += magnitude;
            }
            baselineMagnitude = sum / magnitudeWindow.size();
        }
    }

    /**
     * Calculate deviation for single axis
     */
    private float calculateDeviation(float value) {
        return Math.abs(value);
    }

    /**
     * Calculate total deviation from baseline
     */
    private float calculateTotalDeviation(float currentMagnitude) {
        return Math.abs(currentMagnitude - baselineMagnitude);
    }

    /**
     * Calculate confidence score based on window stability
     * Higher score = more stable readings = higher confidence
     */
    private float calculateConfidenceScore() {
        if (magnitudeWindow.size() < 2) {
            return 0.5f;  // Low confidence with few samples
        }

        // Calculate standard deviation
        float mean = baselineMagnitude;
        float sumSquaredDiff = 0;

        for (Float magnitude : magnitudeWindow) {
            sumSquaredDiff += (magnitude - mean) * (magnitude - mean);
        }

        float variance = sumSquaredDiff / magnitudeWindow.size();
        float stdDev = (float) Math.sqrt(variance);

        // Convert stdDev to confidence (lower stdDev = higher confidence)
        // Assuming stdDev > 1.0 = 0% confidence, stdDev < 0.1 = 100% confidence
        float confidence = 1.0f - Math.min(stdDev / 2.0f, 1.0f);
        return Math.max(0.0f, Math.min(1.0f, confidence));
    }
}
