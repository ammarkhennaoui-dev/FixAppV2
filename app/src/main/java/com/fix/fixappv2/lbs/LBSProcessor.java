package com.fix.fixappv2.lbs;

import com.fix.fixappv2.ifl.IFLData;

/**
 * LBSProcessor
 * Luminance-Based Segmentation Layer
 * Processes IFL data and outputs unified acceleration data
 * 
 * Rule: No change or invention of LBS functions.
 * 
 * Flow: IFLData → LBSProcessor → LBSData → UAD
 */
public class LBSProcessor {

    private LBSDataListener dataListener;

    // Callback interface
    public interface LBSDataListener {
        void onLBSDataProcessed(LBSData data);
    }

    // Constructor
    public LBSProcessor(LBSDataListener listener) {
        this.dataListener = listener;
    }

    /**
     * Process IFL data through LBS
     * 
     * LBS Methodology:
     * - Direct pass-through of filtered data
     * - No modification to acceleration values
     * - Prepare data for UAD processing
     */
    public void processIFLData(IFLData iflData) {
        if (iflData == null) {
            return;
        }

        // LBS Processing: Direct pass-through
        // (No modification - LBS methodology as established)
        float x = iflData.getX();
        float y = iflData.getY();
        float z = iflData.getZ();
        float magnitude = iflData.getMagnitude();
        long timestamp = iflData.getTimestamp();

        // Create LBS data
        LBSData lbsData = new LBSData(timestamp, x, y, z, magnitude);

        // Notify listener
        if (dataListener != null) {
            dataListener.onLBSDataProcessed(lbsData);
        }
    }
}
