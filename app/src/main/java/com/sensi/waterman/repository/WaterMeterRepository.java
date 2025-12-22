package com.sensi.waterman.repository;

import android.content.Context;
import android.util.Log;

import com.sensi.waterman.Counter;
import com.sensi.waterman.DatabaseHelper;
import com.sensi.waterman.User;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Repository pattern for data access
 * Provides a clean API for data operations and handles threading
 */
public class WaterMeterRepository {
    
    private static final String TAG = "WaterMeterRepository";
    private static WaterMeterRepository instance;
    private final DatabaseHelper dbHelper;
    private final ExecutorService executorService;
    
    private WaterMeterRepository(Context context) {
        dbHelper = new DatabaseHelper(context.getApplicationContext());
        executorService = Executors.newFixedThreadPool(4);
    }
    
    public static synchronized WaterMeterRepository getInstance(Context context) {
        if (instance == null) {
            instance = new WaterMeterRepository(context);
        }
        return instance;
    }
    
    // User Operations
    public interface UserCallback {
        void onSuccess(boolean result);
        void onError(String error);
    }
    
    public interface UsersCallback {
        void onSuccess(List<User> users);
        void onError(String error);
    }
    
    public void checkUser(String username, String password, UserCallback callback) {
        executorService.execute(() -> {
            try {
                boolean result = dbHelper.checkUser(username, password);
                callback.onSuccess(result);
            } catch (Exception e) {
                Log.e(TAG, "Error checking user", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void addUser(String username, String password, String role, UserCallback callback) {
        executorService.execute(() -> {
            try {
                boolean result = dbHelper.addUser(username, password, role);
                callback.onSuccess(result);
            } catch (Exception e) {
                Log.e(TAG, "Error adding user", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void getAllUsers(UsersCallback callback) {
        executorService.execute(() -> {
            try {
                List<User> users = dbHelper.getAllUsers();
                callback.onSuccess(users);
            } catch (Exception e) {
                Log.e(TAG, "Error getting users", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void updateUser(int id, String username, String password, UserCallback callback) {
        executorService.execute(() -> {
            try {
                boolean result = dbHelper.updateUser(id, username, password);
                callback.onSuccess(result);
            } catch (Exception e) {
                Log.e(TAG, "Error updating user", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void deleteUser(int id, UserCallback callback) {
        executorService.execute(() -> {
            try {
                boolean result = dbHelper.deleteUser(id);
                callback.onSuccess(result);
            } catch (Exception e) {
                Log.e(TAG, "Error deleting user", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    // Counter Operations
    public interface CountersCallback {
        void onSuccess(List<Counter> counters);
        void onError(String error);
    }
    
    public interface CounterCallback {
        void onSuccess(boolean result);
        void onError(String error);
    }
    
    public void getAllCounters(CountersCallback callback) {
        executorService.execute(() -> {
            try {
                List<Counter> counters = dbHelper.getAllCounters();
                callback.onSuccess(counters);
            } catch (Exception e) {
                Log.e(TAG, "Error getting counters", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void addCounter(String number, String owner, String location, CounterCallback callback) {
        executorService.execute(() -> {
            try {
                boolean result = dbHelper.addCounter(number, owner, location);
                callback.onSuccess(result);
            } catch (Exception e) {
                Log.e(TAG, "Error adding counter", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void deleteCounter(String number, CounterCallback callback) {
        executorService.execute(() -> {
            try {
                boolean result = dbHelper.deleteCounter(number);
                callback.onSuccess(result);
            } catch (Exception e) {
                Log.e(TAG, "Error deleting counter", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    // Statistics
    public interface StatsCallback {
        void onSuccess(int count);
        void onError(String error);
    }
    
    public void getCounterCount(StatsCallback callback) {
        executorService.execute(() -> {
            try {
                int count = dbHelper.nbr_counters();
                callback.onSuccess(count);
            } catch (Exception e) {
                Log.e(TAG, "Error getting counter count", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void getScannedCountersCount(StatsCallback callback) {
        executorService.execute(() -> {
            try {
                int count = dbHelper.scanned_counters();
                callback.onSuccess(count);
            } catch (Exception e) {
                Log.e(TAG, "Error getting scanned counters count", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void getNotScannedCountersCount(StatsCallback callback) {
        executorService.execute(() -> {
            try {
                int count = dbHelper.notScannedCounters();
                callback.onSuccess(count);
            } catch (Exception e) {
                Log.e(TAG, "Error getting not scanned counters count", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    // Reading Operations
    public interface ReadingCallback {
        void onSuccess(boolean result);
        void onError(String error);
    }
    
    public void insertReading(int counterId, int userId, double consumption, 
                             String dateTime, double amountDue, ReadingCallback callback) {
        executorService.execute(() -> {
            try {
                boolean result = dbHelper.insertReading(counterId, userId, consumption, dateTime, amountDue);
                callback.onSuccess(result);
            } catch (Exception e) {
                Log.e(TAG, "Error inserting reading", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    public void updateReading(int counterId, double consumption, 
                             String dateTime, double amountDue, ReadingCallback callback) {
        executorService.execute(() -> {
            try {
                boolean result = dbHelper.updateReadingByCounterId(counterId, consumption, dateTime, amountDue);
                callback.onSuccess(result);
            } catch (Exception e) {
                Log.e(TAG, "Error updating reading", e);
                callback.onError(e.getMessage());
            }
        });
    }
    
    // Cleanup
    public void shutdown() {
        executorService.shutdown();
    }
}
