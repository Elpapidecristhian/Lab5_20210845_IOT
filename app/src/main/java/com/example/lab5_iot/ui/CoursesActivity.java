package com.example.lab5_iot.ui;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import com.example.lab5_iot.R;
import com.example.lab5_iot.data.CourseRepository;
import com.example.lab5_iot.model.Course;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.List;

public class CoursesActivity extends AppCompatActivity implements CoursesAdapter.CourseActions {
    private CourseRepository repo;
    private CoursesAdapter adapter;
    private TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        repo = new CourseRepository(this);
        tvEmpty = findViewById(R.id.tvEmpty);
        RecyclerView rv = findViewById(R.id.recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CoursesAdapter(this, this);
        rv.setAdapter(adapter);

        findViewById(R.id.fabAdd).setOnClickListener(v ->
                startActivity(new Intent(this, NewCourseActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Course> list = repo.getAll();
        adapter.submit(list);
        tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDelete(Course c) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar curso")
                .setMessage("¿Deseas eliminar " + c.name + "?")
                .setPositiveButton("Sí", (d, w) -> { repo.delete(c.id); onResume(); })
                .setNegativeButton("No", null)
                .show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
