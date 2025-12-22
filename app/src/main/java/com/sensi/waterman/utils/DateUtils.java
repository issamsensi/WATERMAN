package com.sensi.waterman.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * Utility class for date and time operations
 */
public class DateUtils {
    
    private static final SimpleDateFormat DATE_FORMAT = 
            new SimpleDateFormat(Constants.DATE_FORMAT, Locale.getDefault());
    private static final SimpleDateFormat DATE_TIME_FORMAT = 
            new SimpleDateFormat(Constants.DATE_TIME_FORMAT, Locale.getDefault());
    
    /**
     * Get current date as formatted string
     * @return Current date in DD-MM-YYYY format
     */
    public static String getCurrentDate() {
        return DATE_FORMAT.format(new Date());
    }
    
    /**
     * Get current date and time as formatted string
     * @return Current date/time in DD-MM-YYYY HH:mm:ss format
     */
    public static String getCurrentDateTime() {
        return DATE_TIME_FORMAT.format(new Date());
    }
    
    /**
     * Format a date to string
     * @param date Date to format
     * @return Formatted date string
     */
    public static String formatDate(Date date) {
        if (date == null) return "";
        return DATE_FORMAT.format(date);
    }
    
    /**
     * Format a date to string with time
     * @param date Date to format
     * @return Formatted date/time string
     */
    public static String formatDateTime(Date date) {
        if (date == null) return "";
        return DATE_TIME_FORMAT.format(date);
    }
    
    /**
     * Parse a date string
     * @param dateString Date string in DD-MM-YYYY format
     * @return Parsed Date object or null if invalid
     */
    public static Date parseDate(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }
        try {
            return DATE_FORMAT.parse(dateString);
        } catch (ParseException e) {
            return null;
        }
    }
    
    /**
     * Parse a date/time string
     * @param dateTimeString Date/time string in DD-MM-YYYY HH:mm:ss format
     * @return Parsed Date object or null if invalid
     */
    public static Date parseDateTime(String dateTimeString) {
        if (dateTimeString == null || dateTimeString.trim().isEmpty()) {
            return null;
        }
        try {
            return DATE_TIME_FORMAT.parse(dateTimeString);
        } catch (ParseException e) {
            return null;
        }
    }
    
    /**
     * Calculate days between two dates
     * @param startDate Start date
     * @param endDate End date
     * @return Number of days between dates
     */
    public static long daysBetween(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            return 0;
        }
        long diffInMillis = Math.abs(endDate.getTime() - startDate.getTime());
        return TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
    }
    
    /**
     * Check if a date is within the last N days
     * @param date Date to check
     * @param days Number of days
     * @return true if date is within last N days
     */
    public static boolean isWithinLastDays(Date date, int days) {
        if (date == null) return false;
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -days);
        Date cutoffDate = cal.getTime();
        
        return date.after(cutoffDate);
    }
    
    /**
     * Check if enough time has passed since last scan (30 days)
     * @param lastScanDate Last scan date
     * @return true if more than 30 days have passed
     */
    public static boolean canRescan(Date lastScanDate) {
        if (lastScanDate == null) return true;
        return daysBetween(lastScanDate, new Date()) >= 30;
    }
    
    /**
     * Get a readable time difference string
     * @param date Past date
     * @return Human readable string like "2 days ago"
     */
    public static String getTimeAgo(Date date) {
        if (date == null) return "Unknown";
        
        long diffInMillis = new Date().getTime() - date.getTime();
        long seconds = TimeUnit.MILLISECONDS.toSeconds(diffInMillis);
        long minutes = TimeUnit.MILLISECONDS.toMinutes(diffInMillis);
        long hours = TimeUnit.MILLISECONDS.toHours(diffInMillis);
        long days = TimeUnit.MILLISECONDS.toDays(diffInMillis);
        
        if (days > 0) {
            return days + " day" + (days > 1 ? "s" : "") + " ago";
        } else if (hours > 0) {
            return hours + " hour" + (hours > 1 ? "s" : "") + " ago";
        } else if (minutes > 0) {
            return minutes + " minute" + (minutes > 1 ? "s" : "") + " ago";
        } else {
            return seconds + " second" + (seconds > 1 ? "s" : "") + " ago";
        }
    }
    
    /**
     * Add days to a date
     * @param date Starting date
     * @param days Number of days to add
     * @return New date
     */
    public static Date addDays(Date date, int days) {
        if (date == null) return null;
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DAY_OF_YEAR, days);
        return cal.getTime();
    }
    
    /**
     * Check if a date string is valid
     * @param dateString Date string to validate
     * @return true if valid
     */
    public static boolean isValidDate(String dateString) {
        return parseDate(dateString) != null;
    }
}
