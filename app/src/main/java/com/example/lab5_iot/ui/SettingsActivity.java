package com.example.lab5_iot.ui;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.EditText;

import com.example.lab5_iot.R;
import com.example.lab5_iot.data.UserPrefs;
import com.example.lab5_iot.notifications.Schedulers;
import com.google.android.material.button.MaterialButton;

public class SettingsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        UserPrefs p = new UserPrefs(this);
        EditText etName = findViewById(R.id.etName);
        EditText etMsg = findViewById(R.id.etMsg);
        EditText etHours = findViewById(R.id.etHours);

        etName.setText(p.getName());
        etMsg.setText(p.getMotivation());
        etHours.setText(String.valueOf(p.getMotivationHours()));

        ((MaterialButton) findViewById(R.id.btnSave)).setOnClickListener(v -> {
            p.setName(etName.getText().toString().trim());
            p.setMotivation(etMsg.getText().toString().trim());
            int h = 6;
            try { h = Integer.parseInt(etHours.getText().toString().trim()); } catch (Exception ignored) {}
            p.setMotivationHours(h);
            Schedulers.scheduleMotivation(this);
            finish();
        });
    }
}
