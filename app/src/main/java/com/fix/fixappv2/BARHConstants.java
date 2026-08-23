package com.fix.fixappv2;

/**
 * BARH Engine Constants
 * FixApp V2 — PHASE 1 Validation
 * 
 * Non-negotiable values as per BARH methodology
 */
public class BARHConstants {

    // ============================================
    // R1 CENTER - Core Reference Point
    // ============================================
    public static final double R1_CENTER = 0.017372303031434187;

    // ============================================
    // REFERENCE BOUNDS
    // ============================================
    public static final double LOWER_BOUND = 0.0053126654518653475;
    public static final double UPPER_BOUND = 0.2763831881245106;

    // ============================================
    // CORNERS (Arkaan) - BARH Validation Points
    // ============================================
    
    /**
     * Corner 1: Lower Bound Validation
     * Tests the sensitivity at minimum threshold
     */
    public static final double CORNER_1_LOWER_BOUND = LOWER_BOUND;

    /**
     * Corner 2: R1 Center Validation
     * Tests the baseline reference point
     */
    public static final double CORNER_2_R1_CENTER = R1_CENTER;

    /**
     * Corner 3: Upper Bound Validation
     * Tests the sensitivity at maximum threshold
     */
    public static final double CORNER_3_UPPER_BOUND = UPPER_BOUND;

    /**
     * Corner 4: Extended Range
     * Reserved for edge case validation
     */
    public static final double CORNER_4_EXTENDED = UPPER_BOUND * 1.5;

    // ============================================
    // VIBRATOR PARAMETERS
    // ============================================
    public static final int VIBRATOR_DURATION_MS = 150;
    public static final int VIBRATOR_AMPLITUDE = 64; // out of 255

    // ============================================
    // PHASE LABELS
    // ============================================
    public static final String PHASE_BASELINE = "BASELINE";
    public static final String PHASE_DISTURBANCE = "DISTURBANCE";
    public static final String PHASE_POST_INTERVENTION = "POST-INTERVENTION";

    // ============================================
    // VERIFICATION STATES
    // ============================================
    public static final String STATE_READY = "READY";
    public static final String STATE_CORRECTION_REQUIRED = "CORRECTION REQUIRED";
    public static final String STATE_INCONCLUSIVE = "INCONCLUSIVE";
    public static final String STATE_NOT_READY = "NOT READY";

}
