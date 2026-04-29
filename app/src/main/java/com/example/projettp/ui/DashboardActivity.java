package com.example.projettp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projettp.R;
import com.example.projettp.auth.AuthSession;
import com.example.projettp.data.UserDao;
import com.example.projettp.model.User;

public class DashboardActivity extends AppCompatActivity {

    private AuthSession session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        session = new AuthSession(this);
        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        Button btnProfile = findViewById(R.id.btnProfile);
        Button btnCourses = findViewById(R.id.btnCourses);
        Button btnLogout = findViewById(R.id.btnLogout);

        User user = new UserDao(this).getById(session.getUserId());
        if (user != null) {
            tvWelcome.setText(getString(R.string.welcome_user, user.fullName, user.role));
        }

        btnProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        btnCourses.setOnClickListener(v -> startActivity(new Intent(this, CourseListActivity.class)));
        btnLogout.setOnClickListener(v -> {
            session.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
