package com.example.projettp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projettp.R;
import com.example.projettp.auth.AuthSession;
import com.example.projettp.data.CourseDao;
import com.example.projettp.model.Course;

public class CourseDetailActivity extends AppCompatActivity {

    private AuthSession session;
    private CourseDao courseDao;

    private long courseId;

    private TextView tvTitle;
    private TextView tvDesc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);

        session = new AuthSession(this);
        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        courseDao = new CourseDao(this);

        courseId = getIntent().getLongExtra(Constants.EXTRA_COURSE_ID, -1);
        if (courseId == -1) {
            finish();
            return;
        }

        tvTitle = findViewById(R.id.tvTitle);
        tvDesc = findViewById(R.id.tvDesc);

        Button btnEdit = findViewById(R.id.btnEdit);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnBack = findViewById(R.id.btnBack);

        btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(this, CourseAddEditActivity.class);
            i.putExtra(Constants.EXTRA_MODE, Constants.MODE_EDIT);
            i.putExtra(Constants.EXTRA_COURSE_ID, courseId);
            startActivity(i);
        });

        btnDelete.setOnClickListener(v -> {
            boolean ok = courseDao.delete(courseId);
            if (ok) {
                Toast.makeText(this, R.string.deleted_ok, Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, R.string.error_generic, Toast.LENGTH_SHORT).show();
            }
        });

        btnBack.setOnClickListener(v -> finish());

        load();
    }

    @Override
    protected void onResume() {
        super.onResume();
        load();
    }

    private void load() {
        Course c = courseDao.getById(courseId);
        if (c == null) {
            Toast.makeText(this, R.string.error_generic, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        tvTitle.setText(c.title);
        tvDesc.setText(c.description == null ? "" : c.description);
    }
}
