package com.example.projettp.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.projettp.auth.PasswordHasher;
import com.example.projettp.model.User;

public class UserDao {
    private final DatabaseHelper helper;

    public UserDao(Context context) {
        this.helper = new DatabaseHelper(context);
    }

    public long createUser(String fullName, String email, String rawPassword, String role) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("full_name", fullName.trim());
        values.put("email", email.trim().toLowerCase());
        values.put("password_hash", PasswordHasher.sha256(rawPassword));
        values.put("role", role);
        values.put("created_at", System.currentTimeMillis());
        return db.insert(DatabaseHelper.TABLE_USERS, null, values);
    }

    public User authenticate(String email, String rawPassword) {
        SQLiteDatabase db = helper.getReadableDatabase();
        String normalizedEmail = email.trim().toLowerCase();
        String pwHash = PasswordHasher.sha256(rawPassword);

        try (Cursor c = db.query(
                DatabaseHelper.TABLE_USERS,
                new String[]{"id", "full_name", "email", "role"},
                "email = ? AND password_hash = ?",
                new String[]{normalizedEmail, pwHash},
                null,
                null,
                null
        )) {
            if (c.moveToFirst()) {
                return new User(
                        c.getLong(0),
                        c.getString(1),
                        c.getString(2),
                        c.getString(3)
                );
            }
            return null;
        }
    }

    public User getById(long userId) {
        SQLiteDatabase db = helper.getReadableDatabase();
        try (Cursor c = db.query(
                DatabaseHelper.TABLE_USERS,
                new String[]{"id", "full_name", "email", "role"},
                "id = ?",
                new String[]{String.valueOf(userId)},
                null,
                null,
                null
        )) {
            if (c.moveToFirst()) {
                return new User(c.getLong(0), c.getString(1), c.getString(2), c.getString(3));
            }
            return null;
        }
    }

    public boolean updateFullName(long userId, String fullName) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("full_name", fullName.trim());
        int rows = db.update(DatabaseHelper.TABLE_USERS, values, "id = ?", new String[]{String.valueOf(userId)});
        return rows > 0;
    }

    public boolean updatePassword(long userId, String rawPassword) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("password_hash", PasswordHasher.sha256(rawPassword));
        int rows = db.update(DatabaseHelper.TABLE_USERS, values, "id = ?", new String[]{String.valueOf(userId)});
        return rows > 0;
    }
}
