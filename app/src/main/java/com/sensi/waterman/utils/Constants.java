package com.sensi.waterman.utils;

public class Constants {
    // Shared Preferences
    public static final String PREFS_NAME = "my_prefs";
    public static final String PREF_USERNAME = "username";
    public static final String PREF_ROLE = "role";
    public static final String PREF_USER_ID = "user_id";
    
    // Database
    public static final String DATABASE_NAME = "water_meter.db";
    public static final int DATABASE_VERSION = 7;
    
    // Tables
    public static final String TABLE_USERS = "users";
    public static final String TABLE_COUNTERS = "counters";
    public static final String TABLE_READINGS = "readings";
    
    // User Roles
    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_USER = "user";
    
    // Request Codes
    public static final int REQUEST_CAMERA_PERMISSION = 100;
    public static final int REQUEST_IMAGE_CAPTURE = 1;
    
    // Intent Extras
    public static final String EXTRA_METER_NUMBER = "meter_number";
    public static final String EXTRA_CONSUMPTION = "consumption";
    public static final String EXTRA_SCAN_DATE = "scan_date";
    public static final String EXTRA_IMAGE_URI = "image_uri";
    
    // Date Format
    public static final String DATE_FORMAT = "dd-MM-yyyy";
    public static final String DATE_TIME_FORMAT = "dd-MM-yyyy HH:mm:ss";
    
    // Messages
    public static final String MSG_EMPTY_FIELDS = "Please enter username and password";
    public static final String MSG_INVALID_CREDENTIALS = "Invalid username or password";
    public static final String MSG_WELCOME_BACK = "welcome back ";
    
    // Water Pricing (MAD per m³)
    public static final double PRICE_PER_CUBIC_METER = 5.0;
    
    private Constants() {
        // Private constructor to prevent instantiation
    }
}
