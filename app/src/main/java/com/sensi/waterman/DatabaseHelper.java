package com.sensi.waterman;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "water_meter.db";
    public static final int DATABASE_VERSION = 6;

    public static final String TABLE_USERS = "users";
    public static final String TABLE_COUNTERS = "counters";
    public static final String TABLE_READINGS = "readings";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "password TEXT, " +
                "role TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_COUNTERS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "number TEXT, " +
                "owner_name TEXT, " +
                "location TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_READINGS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "counter_id INTEGER, " +
                "user_id INTEGER, " +
                "consumation REAL, " +
                "date_time TEXT, " +
                "amount_due REAL, " +
                "FOREIGN KEY(counter_id) REFERENCES counters(id), " +
                "FOREIGN KEY(user_id) REFERENCES users(id))");

        db.execSQL("INSERT INTO " + TABLE_USERS + " (username, password, role) VALUES " +
                "('issam', 'issam123', 'admin')," +
                "('ali', 'ali123', 'user')," +
                "('hassan', 'hassan123', 'user')");

        db.execSQL("INSERT INTO " + TABLE_COUNTERS + "(number, owner_name, location) VALUES " +
                "('M251383','amghar hassan','sidi yahia oussaad')");

    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE username=? AND password=?", new String[]{username, password});
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }
    public boolean addUser(String username, String pw, String role){
        if(checkUser(username,pw)){
            return false;
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("username", username);
        values.put("password", pw);
        values.put("role", role);

        long result = db.insert("users", null, values);
        return result != -1;
    }

    public boolean addCounter(String num, String owner, String location){
        if (isCounterIdExist(getIdCounter(num))){
            return false;
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("number", num);
        values.put("owner_name", owner);
        values.put("location", location);

        long result = db.insert("counters", null, values);
        return result != -1;
    }




    public boolean deleteCounter(String number) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("counters", "number=?", new String[]{number});
        return result > 0;
    }



    public int getIdCounter(String num){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM counters where number=?", new String[]{num});
        int id = -1;
        if (cursor.moveToFirst()) {
            id = cursor.getInt(0);
        }
        cursor.close();
        return id;
    }
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users", null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String username = cursor.getString(1);
                String password = cursor.getString(2);
                String role = cursor.getString(3);
                list.add(new User(id, username, password, role));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public boolean updateUser(int id, String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);
        int rows = db.update("users", values, "id=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public boolean deleteUser(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete("users", "id=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public double amountDue(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT amount_due FROM readings WHERE counter_id=?", new String[]{String.valueOf(id)});
        double amount = 0.0;
        if (cursor.moveToFirst()) {
            amount = cursor.getDouble(0);
        }
        cursor.close();
        return amount;
    }

    public String userRole(String username, String password){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT role FROM users WHERE username=? AND password=?", new String[]{username, password});
        String role = null;
        if (cursor.moveToFirst()) {
            role = cursor.getString(0);
        }
        cursor.close();
        return role;
    }

    public String adresse(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT location FROM counters WHERE id=?", new String[]{String.valueOf(id)});
        String adresse = null;
        if (cursor.moveToFirst()) {
            adresse = cursor.getString(0);
        }
        cursor.close();
        return adresse;
    }

    public int nbr_counters() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT count(*) FROM counters", null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }

    public int scanned_counters() {
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT COUNT(*) FROM readings " +
                "WHERE julianday('now') - julianday(strftime('%Y-%m-%d', substr(date_time, 7, 4) || '-' || substr(date_time, 4, 2) || '-' || substr(date_time, 1, 2))) <= 30";

        Cursor cursor = db.rawQuery(query, null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }

    public int notScannedCounters() {
        int total = nbr_counters();
        int scanned = scanned_counters();
        return total - scanned;
    }


    public boolean insertReading(int counterId, int userId, double consumation, String dateTime, double amountDue) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("counter_id", counterId);
        values.put("user_id", userId);
        values.put("consumation", consumation);
        values.put("date_time", dateTime);
        values.put("amount_due", amountDue);

        long result = db.insert("readings", null, values);
        return result != -1;
    }

    public boolean updateReadingByCounterId(int counterId, double newConsumation, String newDateTime, double newAmountDue) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("consumation", newConsumation);
        values.put("date_time", newDateTime);
        values.put("amount_due", newAmountDue);

        int result = db.update("readings", values, "counter_id = ?", new String[]{String.valueOf(counterId)});
        return result > 0;
    }

    public boolean isCounterIdExistsR(int counterId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT 1 FROM readings WHERE counter_id = ? LIMIT 1", new String[]{String.valueOf(counterId)});
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    public boolean isCounterIdExist(int counterId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT 1 FROM counters WHERE id = ? LIMIT 1", new String[]{String.valueOf(counterId)});
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    public String getDate(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT date_time FROM readings WHERE counter_id=?", new String[]{String.valueOf(id)});
        String date = null;
        if (cursor.moveToFirst()) {
            date = cursor.getString(0);
        }
        cursor.close();
        return date;
    }

    public double getConsumation(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT consumation FROM readings WHERE counter_id=?", new String[]{String.valueOf(id)});
        double con = 0.00;
        if (cursor.moveToFirst()) {
            con = cursor.getDouble(0);
        }
        cursor.close();
        return con;
    }

    public String getOwner(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT owner_name FROM counters WHERE id=?", new String[]{String.valueOf(id)});
        String owner = null;
        if (cursor.moveToFirst()) {
            owner = cursor.getString(0);
        }
        cursor.close();
        return owner;
    }

    public int getUserId(String username, String password){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM users WHERE username=? AND password=?", new String[]{username, password});
        int user_id = -1;
        if (cursor.moveToFirst()) {
            user_id = cursor.getInt(0);
        }
        cursor.close();
        return user_id;
    }

    public List<Counter> getAllCounters() {
        List<Counter> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT counters.number, counters.owner_name, readings.consumation " +
                "FROM counters LEFT JOIN readings ON counters.id = readings.counter_id", null);

        if (cursor.moveToFirst()) {
            do {
                String number = cursor.getString(0);
                String owner = cursor.getString(1);
                String consumation = cursor.getString(2);
                if (consumation == null) consumation = "0";

                list.add(new Counter(number, owner, consumation));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return list;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_READINGS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUNTERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }
}
