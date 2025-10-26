package com.example.lab5_iot.ui;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.*;

import com.example.lab5_iot.R;
import com.example.lab5_iot.data.CourseRepository;
import com.example.lab5_iot.model.Category;
import com.example.lab5_iot.model.Course;
import com.example.lab5_iot.notifications.Schedulers;

import java.util.Calendar;

public class NewCourseActivity extends AppCompatActivity {
    private long selectedMillis = System.currentTimeMillis() + 3600_000L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_course);

        EditText etName = findViewById(R.id.etName);
        Spinner spCat = findViewById(R.id.spCategory);
        Spinner spType = findViewById(R.id.spType);
        EditText etValue = findViewById(R.id.etValue);
        EditText etSuggestion = findViewById(R.id.etSuggestion);
        Button btnDate = findViewById(R.id.btnPickDate);
        Button btnTime = findViewById(R.id.btnPickTime);
        Button btnSave = findViewById(R.id.btnSave);

        spCat.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, Category.values()));
        spType.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, Course.FreqType.values()));

        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(selectedMillis);
        btnDate.setText(cal.get(Calendar.DAY_OF_MONTH) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" + cal.get(Calendar.YEAR));
        btnTime.setText(String.format("%02d:%02d", cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE)));

        btnDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            c.setTimeInMillis(selectedMillis);
            new DatePickerDialog(this, (view, y, m, d) -> {
                c.set(y, m, d);
                selectedMillis = c.getTimeInMillis();
                btnDate.setText(d + "/" + (m + 1) + "/" + y);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnTime.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            c.setTimeInMillis(selectedMillis);
            new TimePickerDialog(this, (view, h, min) -> {
                c.set(Calendar.HOUR_OF_DAY, h);
                c.set(Calendar.MINUTE, min);
                selectedMillis = c.getTimeInMillis();
                btnTime.setText(String.format("%02d:%02d", h, min));
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            int val = 1;
            try { val = Integer.parseInt(etValue.getText().toString().trim()); } catch (Exception ignored) {}
            Course c = Course.create(name,
                    (Category) spCat.getSelectedItem(),
                    (Course.FreqType) spType.getSelectedItem(),
                    Math.max(1, val),
                    selectedMillis,
                    etSuggestion.getText().toString().trim());
            CourseRepository repo = new CourseRepository(this);
            repo.upsert(c);
            Schedulers.scheduleCourse(this, c);
            finish();
        });
    }
}
