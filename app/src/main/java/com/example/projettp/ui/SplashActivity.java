package com.example.projettp.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projettp.R;
import com.example.projettp.auth.AuthSession;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        AuthSession session = new AuthSession(this);
        Intent next = session.isLoggedIn()
                ? new Intent(this, DashboardActivity.class)
                : new Intent(this, LoginActivity.class);
        startActivity(next);
        finish();
    }
}
