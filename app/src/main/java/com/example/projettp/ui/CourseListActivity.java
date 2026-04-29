package com.example.projettp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projettp.R;
import com.example.projettp.auth.AuthSession;
import com.example.projettp.data.CourseDao;
import com.example.projettp.model.Course;

import java.util.List;

public class CourseListActivity extends AppCompatActivity {

    private AuthSession session;
    private CourseDao courseDao;

    private EditText etSearch;
    private CourseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_list);

        session = new AuthSession(this);
        if (!session.isLoggedIn()) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        courseDao = new CourseDao(this);

        etSearch = findViewById(R.id.etSearch);
        Button btnSearch = findViewById(R.id.btnSearch);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnBack = findViewById(R.id.btnBack);

        RecyclerView rv = findViewById(R.id.recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CourseAdapter(this::openDetail);
        rv.setAdapter(adapter);

        btnSearch.setOnClickListener(v -> reload());
        btnAdd.setOnClickListener(v -> {
            Intent i = new Intent(this, CourseAddEditActivity.class);
            i.putExtra(Constants.EXTRA_MODE, Constants.MODE_ADD);
            startActivity(i);
        });
        btnBack.setOnClickListener(v -> finish());

        reload();
    }

    @Override
    protected void onResume() {
        super.onResume();
        reload();
    }

    private void reload() {
        String q = etSearch.getText().toString();
        List<Course> items = courseDao.searchByTitle(q);
        adapter.submit(items);
    }

    private void openDetail(Course course) {
        Intent i = new Intent(this, CourseDetailActivity.class);
        i.putExtra(Constants.EXTRA_COURSE_ID, course.id);
        startActivity(i);
    }
}
