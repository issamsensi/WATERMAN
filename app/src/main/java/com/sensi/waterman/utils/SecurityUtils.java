package com.sensi.waterman.utils;

import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class SecurityUtils {
    
    private static final String TAG = "SecurityUtils";
    private static final String HASH_ALGORITHM = "SHA-256";
    
    /**
     * Hash a password using SHA-256
     * @param password Plain text password
     * @return Hashed password
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
            byte[] hash = digest.digest(password.getBytes());
            return bytesToHex(hash);
        } catch (NoSuchAlgorithmException e) {
            Log.e(TAG, "Error hashing password", e);
            return null;
        }
    }
    
    /**
     * Verify a password against a hash
     * @param password Plain text password
     * @param hashedPassword Hashed password
     * @return true if password matches
     */
    public static boolean verifyPassword(String password, String hashedPassword) {
        String hash = hashPassword(password);
        return hash != null && hash.equals(hashedPassword);
    }
    
    /**
     * Convert byte array to hex string
     */
    private static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
    
    /**
     * Validate input to prevent SQL injection
     * @param input User input
     * @return true if input is safe
     */
    public static boolean isValidInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        // Check for SQL injection patterns
        String[] sqlKeywords = {"--", ";", "/*", "*/", "xp_", "sp_", "DROP", "DELETE", "INSERT", "UPDATE", "SELECT"};
        String upperInput = input.toUpperCase();
        for (String keyword : sqlKeywords) {
            if (upperInput.contains(keyword.toUpperCase())) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Sanitize input by removing dangerous characters
     */
    public static String sanitizeInput(String input) {
        if (input == null) return "";
        return input.replaceAll("[;'\"\\\\]", "").trim();
    }
}
