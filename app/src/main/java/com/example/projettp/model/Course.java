package com.example.projettp.model;

public class Course {
    public long id;
    public String title;
    public String description;
    public long createdBy;

    public Course() {
    }

    public Course(long id, String title, String description, long createdBy) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.createdBy = createdBy;
    }
}
