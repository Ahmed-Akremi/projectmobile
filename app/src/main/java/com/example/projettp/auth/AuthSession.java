package com.example.projettp.auth;

import android.content.Context;
import android.content.SharedPreferences;

public class AuthSession {
    private static final String PREFS_NAME = "auth_session";
    private static final String KEY_USER_ID = "user_id";

    private final SharedPreferences prefs;

    public AuthSession(Context context) {
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public boolean isLoggedIn() {
        return getUserId() != -1;
    }

    public long getUserId() {
        return prefs.getLong(KEY_USER_ID, -1);
    }

    public void login(long userId) {
        prefs.edit().putLong(KEY_USER_ID, userId).apply();
    }

    public void logout() {
        prefs.edit().remove(KEY_USER_ID).apply();
    }
}
