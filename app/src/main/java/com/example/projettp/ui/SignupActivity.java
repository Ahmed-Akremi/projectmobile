package com.example.projettp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projettp.R;
import com.example.projettp.auth.AuthSession;
import com.example.projettp.data.UserDao;

public class SignupActivity extends AppCompatActivity {

    private EditText etFullName;
    private EditText etEmail;
    private EditText etPassword;
    private Spinner spRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        spRole = findViewById(R.id.spRole);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.roles_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spRole.setAdapter(adapter);

        Button btnSignup = findViewById(R.id.btnSignup);
        TextView tvGoLogin = findViewById(R.id.tvGoLogin);

        btnSignup.setOnClickListener(v -> doSignup());
        tvGoLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void doSignup() {
        String fullName = etFullName.getText().toString();
        String email = etEmail.getText().toString();
        String password = etPassword.getText().toString();
        String roleLabel = spRole.getSelectedItem().toString();
        String role = roleLabel.equalsIgnoreCase(getString(R.string.role_formateur_label))
                ? "FORMATEUR"
                : "ETUDIANT";

        if (fullName.trim().isEmpty() || email.trim().isEmpty() || password.isEmpty()) {
            Toast.makeText(this, R.string.error_fill_all, Toast.LENGTH_SHORT).show();
            return;
        }
        if (password.length() < 4) {
            Toast.makeText(this, R.string.error_password_short, Toast.LENGTH_SHORT).show();
            return;
        }

        UserDao userDao = new UserDao(this);
        long newId = userDao.createUser(fullName, email, password, role);
        if (newId == -1) {
            Toast.makeText(this, R.string.error_signup_email, Toast.LENGTH_SHORT).show();
            return;
        }

        new AuthSession(this).login(newId);
        startActivity(new Intent(this, DashboardActivity.class));
        finish();
    }
}
