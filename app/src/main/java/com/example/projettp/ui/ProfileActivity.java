package com.example.projettp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projettp.R;
import com.example.projettp.auth.AuthSession;
import com.example.projettp.data.UserDao;
import com.example.projettp.model.User;

public class ProfileActivity extends AppCompatActivity {

    private AuthSession session;
    private UserDao userDao;

    private TextView tvEmail;
    private TextView tvRole;
    private EditText etFullName;
    private EditText etNewPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        session = new AuthSession(this);
        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        userDao = new UserDao(this);

        tvEmail = findViewById(R.id.tvEmail);
        tvRole = findViewById(R.id.tvRole);
        etFullName = findViewById(R.id.etFullName);
        etNewPassword = findViewById(R.id.etNewPassword);

        Button btnSave = findViewById(R.id.btnSave);
        Button btnBack = findViewById(R.id.btnBack);

        btnSave.setOnClickListener(v -> save());
        btnBack.setOnClickListener(v -> finish());

        load();
    }

    private void load() {
        User user = userDao.getById(session.getUserId());
        if (user == null) {
            Toast.makeText(this, R.string.error_generic, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvEmail.setText(user.email);
        tvRole.setText(user.role);
        etFullName.setText(user.fullName);
    }

    private void save() {
        String fullName = etFullName.getText().toString();
        String newPassword = etNewPassword.getText().toString();

        if (fullName.trim().isEmpty()) {
            Toast.makeText(this, R.string.error_fill_all, Toast.LENGTH_SHORT).show();
            return;
        }

        boolean okName = userDao.updateFullName(session.getUserId(), fullName);
        boolean okPw = true;
        if (!newPassword.isEmpty()) {
            if (newPassword.length() < 4) {
                Toast.makeText(this, R.string.error_password_short, Toast.LENGTH_SHORT).show();
                return;
            }
            okPw = userDao.updatePassword(session.getUserId(), newPassword);
        }

        if (okName && okPw) {
            Toast.makeText(this, R.string.profile_saved, Toast.LENGTH_SHORT).show();
            etNewPassword.setText("");
            load();
        } else {
            Toast.makeText(this, R.string.error_generic, Toast.LENGTH_SHORT).show();
        }
    }
}
