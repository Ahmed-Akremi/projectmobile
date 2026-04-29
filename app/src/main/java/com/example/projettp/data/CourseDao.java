package com.example.projettp.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.projettp.model.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseDao {
    private final DatabaseHelper helper;

    public CourseDao(Context context) {
        this.helper = new DatabaseHelper(context);
    }

    public long create(String title, String description, long createdBy) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", title.trim());
        values.put("description", description == null ? null : description.trim());
        values.put("created_by", createdBy);
        values.put("created_at", System.currentTimeMillis());
        return db.insert(DatabaseHelper.TABLE_COURSES, null, values);
    }

    public boolean update(long id, String title, String description) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("title", title.trim());
        values.put("description", description == null ? null : description.trim());
        int rows = db.update(DatabaseHelper.TABLE_COURSES, values, "id = ?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public boolean delete(long id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_COURSES, "id = ?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public Course getById(long id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        try (Cursor c = db.query(
                DatabaseHelper.TABLE_COURSES,
                new String[]{"id", "title", "description", "created_by"},
                "id = ?",
                new String[]{String.valueOf(id)},
                null,
                null,
                null
        )) {
            if (c.moveToFirst()) {
                return new Course(c.getLong(0), c.getString(1), c.getString(2), c.getLong(3));
            }
            return null;
        }
    }

    public List<Course> listAll() {
        SQLiteDatabase db = helper.getReadableDatabase();
        List<Course> out = new ArrayList<>();
        try (Cursor c = db.query(
                DatabaseHelper.TABLE_COURSES,
                new String[]{"id", "title", "description", "created_by"},
                null,
                null,
                null,
                null,
                "id DESC"
        )) {
            while (c.moveToNext()) {
                out.add(new Course(c.getLong(0), c.getString(1), c.getString(2), c.getLong(3)));
            }
        }
        return out;
    }

    public List<Course> searchByTitle(String query) {
        SQLiteDatabase db = helper.getReadableDatabase();
        List<Course> out = new ArrayList<>();
        String q = query == null ? "" : query.trim();
        if (q.isEmpty()) {
            return listAll();
        }
        try (Cursor c = db.query(
                DatabaseHelper.TABLE_COURSES,
                new String[]{"id", "title", "description", "created_by"},
                "title LIKE ?",
                new String[]{"%" + q + "%"},
                null,
                null,
                "id DESC"
        )) {
            while (c.moveToNext()) {
                out.add(new Course(c.getLong(0), c.getString(1), c.getString(2), c.getLong(3)));
            }
        }
        return out;
    }
}
