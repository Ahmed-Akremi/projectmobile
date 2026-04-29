package com.example.projettp.model;

public class User {
    public long id;
    public String fullName;
    public String email;
    public String role; // "ETUDIANT" or "FORMATEUR"

    public User() {
    }

    public User(long id, String fullName, String email, String role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }
}
