package com.example.projettp.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "lms.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE_USERS = "users";
    public static final String TABLE_COURSES = "courses";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE " + TABLE_USERS + " (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "full_name TEXT NOT NULL," +
                        "email TEXT NOT NULL UNIQUE," +
                        "password_hash TEXT NOT NULL," +
                        "role TEXT NOT NULL," +
                        "created_at INTEGER NOT NULL" +
                        ")"
        );

        db.execSQL(
                "CREATE TABLE " + TABLE_COURSES + " (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "title TEXT NOT NULL," +
                        "description TEXT," +
                        "created_by INTEGER NOT NULL," +
                        "created_at INTEGER NOT NULL" +
                        ")"
        );

        db.execSQL("CREATE INDEX idx_courses_title ON " + TABLE_COURSES + "(title)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }
}
