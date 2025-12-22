package com.sensi.waterman.utils;

import android.text.TextUtils;
import android.util.Patterns;
import java.util.regex.Pattern;

public class ValidationUtils {
    
    // Pattern for counter number (e.g., M251383)
    private static final Pattern COUNTER_PATTERN = Pattern.compile("^[A-Z]{1,3}\\d{5,6}$");
    
    // Pattern for consumption (e.g., 12345.67)
    private static final Pattern CONSUMPTION_PATTERN = Pattern.compile("^\\d+(\\.\\d{1,2})?$");
    
    /**
     * Validate username
     * @param username Username to validate
     * @return true if valid
     */
    public static boolean isValidUsername(String username) {
        if (TextUtils.isEmpty(username)) {
            return false;
        }
        // Username should be 3-20 characters, alphanumeric
        return username.matches("^[a-zA-Z0-9_]{3,20}$");
    }
    
    /**
     * Validate password strength
     * @param password Password to validate
     * @return true if valid
     */
    public static boolean isValidPassword(String password) {
        if (TextUtils.isEmpty(password)) {
            return false;
        }
        // Password should be at least 6 characters
        return password.length() >= 6;
    }
    
    /**
     * Validate counter number format
     * @param counterNumber Counter number to validate
     * @return true if valid
     */
    public static boolean isValidCounterNumber(String counterNumber) {
        if (TextUtils.isEmpty(counterNumber)) {
            return false;
        }
        return COUNTER_PATTERN.matcher(counterNumber).matches();
    }
    
    /**
     * Validate consumption value
     * @param consumption Consumption value as string
     * @return true if valid
     */
    public static boolean isValidConsumption(String consumption) {
        if (TextUtils.isEmpty(consumption)) {
            return false;
        }
        try {
            double value = Double.parseDouble(consumption);
            return value >= 0 && value <= 999999.99 && CONSUMPTION_PATTERN.matcher(consumption).matches();
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Validate email format
     * @param email Email to validate
     * @return true if valid
     */
    public static boolean isValidEmail(String email) {
        return !TextUtils.isEmpty(email) && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }
    
    /**
     * Validate phone number (Moroccan format)
     * @param phone Phone number to validate
     * @return true if valid
     */
    public static boolean isValidPhoneNumber(String phone) {
        if (TextUtils.isEmpty(phone)) {
            return false;
        }
        // Moroccan phone: +212XXXXXXXXX or 0XXXXXXXXX (10 digits starting with 0)
        return phone.matches("^(\\+212|0)[5-7]\\d{8}$");
    }
    
    /**
     * Validate location/address
     * @param location Location to validate
     * @return true if valid
     */
    public static boolean isValidLocation(String location) {
        if (TextUtils.isEmpty(location)) {
            return false;
        }
        // Location should be 3-100 characters
        return location.trim().length() >= 3 && location.trim().length() <= 100;
    }
    
    /**
     * Validate owner name
     * @param name Owner name to validate
     * @return true if valid
     */
    public static boolean isValidOwnerName(String name) {
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        // Name should be 2-50 characters, letters and spaces
        return name.trim().length() >= 2 && name.trim().length() <= 50;
    }
}
