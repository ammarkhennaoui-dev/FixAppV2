package com.fix.fixappv2.uad;

import com.fix.fixappv2.lbs.LBSData;

/**
 * UADProcessor
 * Unified Acceleration Data Layer
 * Processes LBS data and outputs unified acceleration data ready for DME
 * 
 * Flow: LBSData → UADProcessor → UADData → DME
 */
public class UADProcessor {

    private UADDataListener dataListener;

    // Callback interface
    public interface UADDataListener {
        void onUADDataProcessed(UADData data);
    }

    // Constructor
    public UADProcessor(UADDataListener listener) {
        this.dataListener = listener;
    }

    /**
     * Process LBS data through UAD
     * 
     * UAD Methodology:
     * - Direct pass-through of LBS data
     * - Prepare measurements for DME processing
     */
    public void processLBSData(LBSData lbsData) {
        if (lbsData == null) {
            return;
        }

        // UAD Processing: Direct pass-through
        float x = lbsData.getX();
        float y = lbsData.getY();
        float z = lbsData.getZ();
        float magnitude = lbsData.getMagnitude();
        long timestamp = lbsData.getTimestamp();

        // Create UAD data
        UADData uadData = new UADData(timestamp, x, y, z, magnitude);

        // Notify listener
        if (dataListener != null) {
            dataListener.onUADDataProcessed(uadData);
        }
    }
}
