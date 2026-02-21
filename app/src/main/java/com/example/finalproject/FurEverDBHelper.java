package com.example.finalproject;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;

public class FurEverDBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "FurEverHome.db";
    private static final int DB_VERSION = 6;

    public static final String TABLE_USERS = "users";
    public static final String COL_USER_ID = "id";
    public static final String COL_USERNAME = "username";
    public static final String COL_EMAIL = "email";
    public static final String COL_PASSWORD = "password";
    public static final String COL_IS_ADMIN = "is_admin";

    public static final String TABLE_PETS = "pets";
    public static final String COL_ID = "_id";
    public static final String COL_NAME = "name";
    public static final String COL_SPECIES = "species";
    public static final String COL_LOCATION = "location";
    public static final String COL_AGE = "age";
    public static final String COL_OWNER_ID = "owner_id";

    public FurEverDBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        
        // ... (Keep User table code the same) ...
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (" + COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COL_USERNAME + " TEXT NOT NULL, " + COL_EMAIL + " TEXT NOT NULL, " + COL_PASSWORD + " TEXT NOT NULL, " + COL_IS_ADMIN + " INTEGER)");

        String createPets = "CREATE TABLE " + TABLE_PETS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT NOT NULL, " +
                COL_SPECIES + " TEXT NOT NULL, " +
                COL_LOCATION + " TEXT, " +
                COL_AGE + " TEXT, " +
                COL_OWNER_ID + " INTEGER DEFAULT 0)";
        db.execSQL(createPets);

        db.execSQL("INSERT INTO " + TABLE_USERS + " (username, email, password, is_admin) VALUES ('admin', 'admin@app.com', '1234', 1)");
        db.execSQL("INSERT INTO " + TABLE_USERS + " (username, email, password, is_admin) VALUES ('user', 'user@app.com', '1234', 0)");

        db.execSQL("INSERT INTO " + TABLE_PETS + " (name, species, location, age) VALUES ('Bunny', 'Rabbit', 'Dammam', '3Y')");
        db.execSQL("INSERT INTO " + TABLE_PETS + " (name, species, location, age) VALUES ('Quackers', 'Duck', 'Hail', '1.3Y')");
        db.execSQL("INSERT INTO " + TABLE_PETS + " (name, species, location, age) VALUES ('Coco', 'Cat', 'Riyadh', '1Y')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PETS);
        onCreate(db);
    }

    // --- AUTHENTICATION ---
    public boolean checkUserLogin(String loginInput, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE (username=? OR email=?) AND password=?", new String[]{loginInput, loginInput, password});
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }

    // Check if Username or Email already exists
    public boolean checkUserExists(String username, String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE username=? OR email=?", new String[]{username, email});
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }

    public void registerUser(String username, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_EMAIL, email);
        values.put(COL_PASSWORD, password);
        values.put(COL_IS_ADMIN, 0);
        db.insert(TABLE_USERS, null, values);
    }

    public int getUserId(String loginInput) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT id FROM " + TABLE_USERS + " WHERE username=? OR email=?", new String[]{loginInput, loginInput});
        int id = -1;
        if (cursor.moveToFirst()) {
            id = cursor.getInt(0);
        }
        cursor.close();
        return id;
    }

    // --- PETS ---

    public Cursor getAllPets() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_PETS + " WHERE " + COL_OWNER_ID + " = 0", null);
    }

    public Cursor getMyPets(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_PETS + " WHERE " + COL_OWNER_ID + " = ?", new String[]{String.valueOf(userId)});
    }

    public void addPet(String name, String species, String location, String age) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_SPECIES, species);
        values.put(COL_LOCATION, location);
        values.put(COL_AGE, age);
        values.put(COL_OWNER_ID, 0);
        db.insert(TABLE_PETS, null, values);
    }


    public void adoptPet(int petId, int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_OWNER_ID, userId);
        db.update(TABLE_PETS, values, "_id=?", new String[]{String.valueOf(petId)});
    }

    public Cursor getPetById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_PETS + " WHERE _id=?", new String[]{String.valueOf(id)});
    }

    // Delete a pet
    public void deletePet(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PETS, COL_ID + "=?", new String[]{String.valueOf(id)});
    }

    // Get ALL pets (even adopted ones) for Admin management
    public Cursor getAllPetsIncludingAdopted() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_PETS, null);
    }

    // Update existing pet (For Edit functionality)
    public void updatePet(int id, String name, String species, String location, String age) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_SPECIES, species);
        values.put(COL_LOCATION, location);
        values.put(COL_AGE, age);
        db.update(TABLE_PETS, values, "_id=?", new String[]{String.valueOf(id)});
    }

}