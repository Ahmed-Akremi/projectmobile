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
import com.example.projettp.data.CourseDao;
import com.example.projettp.model.Course;

public class CourseAddEditActivity extends AppCompatActivity {

    private AuthSession session;
    private CourseDao courseDao;

    private String mode;
    private long courseId;

    private TextView tvHeader;
    private EditText etTitle;
    private EditText etDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_add_edit);

        session = new AuthSession(this);
        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        courseDao = new CourseDao(this);

        mode = getIntent().getStringExtra(Constants.EXTRA_MODE);
        courseId = getIntent().getLongExtra(Constants.EXTRA_COURSE_ID, -1);

        tvHeader = findViewById(R.id.tvHeader);
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);

        Button btnSave = findViewById(R.id.btnSave);
        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());
        btnSave.setOnClickListener(v -> save());

        if (Constants.MODE_EDIT.equals(mode)) {
            tvHeader.setText(R.string.edit_course);
            load();
        } else {
            tvHeader.setText(R.string.add_course);
        }
    }

    private void load() {
        if (courseId == -1) {
            finish();
            return;
        }
        Course c = courseDao.getById(courseId);
        if (c == null) {
            finish();
            return;
        }
        etTitle.setText(c.title);
        etDescription.setText(c.description == null ? "" : c.description);
    }

    private void save() {
        String title = etTitle.getText().toString();
        String description = etDescription.getText().toString();

        if (title.trim().isEmpty()) {
            Toast.makeText(this, R.string.error_fill_all, Toast.LENGTH_SHORT).show();
            return;
        }

        if (Constants.MODE_EDIT.equals(mode)) {
            if (courseId == -1) {
                finish();
                return;
            }
            boolean ok = courseDao.update(courseId, title, description);
            if (ok) {
                Toast.makeText(this, R.string.saved_ok, Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, R.string.error_generic, Toast.LENGTH_SHORT).show();
            }
        } else {
            long id = courseDao.create(title, description, session.getUserId());
            if (id == -1) {
                Toast.makeText(this, R.string.error_generic, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, R.string.saved_ok, Toast.LENGTH_SHORT).show();
                finish();
            }
        }
    }
}
