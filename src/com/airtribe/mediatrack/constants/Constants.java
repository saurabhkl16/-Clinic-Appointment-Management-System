package com.airtribe.mediatrack.constants;

public class Constants {
    // Private constructor → prevent object creation
    private Constants() {}

    // GST Rates
    public static final double GST_5 = 0.05;
    public static final double GST_12 = 0.12;
    public static final double GST_18 = 0.18;
    public static final double GST_28 = 0.28;

    // Default tax for hospital billing
    public static final double DEFAULT_GST = GST_18;

    // File paths (optional use)
    public static final String CSV_FILE_PATH = "data/bills.csv";

    // Currency
    public static final String CURRENCY = "INR";
}
