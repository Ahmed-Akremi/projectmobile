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

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail;
    private EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvGoSignup = findViewById(R.id.tvGoSignup);

        btnLogin.setOnClickListener(v -> doLogin());
        tvGoSignup.setOnClickListener(v -> {
            startActivity(new Intent(this, SignupActivity.class));
        });
    }

    private void doLogin() {
        String email = etEmail.getText().toString();
        String password = etPassword.getText().toString();

        if (email.trim().isEmpty() || password.isEmpty()) {
            Toast.makeText(this, R.string.error_fill_all, Toast.LENGTH_SHORT).show();
            return;
        }

        UserDao userDao = new UserDao(this);
        User user = userDao.authenticate(email, password);
        if (user == null) {
            Toast.makeText(this, R.string.error_login, Toast.LENGTH_SHORT).show();
            return;
        }

        new AuthSession(this).login(user.id);
        startActivity(new Intent(this, DashboardActivity.class));
        finish();
    }
}
