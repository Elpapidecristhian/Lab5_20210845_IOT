package com.example.lab5_iot.ui;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.lab5_iot.R;
import com.example.lab5_iot.data.UserPrefs;
import com.example.lab5_iot.notifications.Schedulers;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class MainActivity extends AppCompatActivity {
    private TextView tvGreeting, tvMotivation;
    private ImageView imgHeader;
    private UserPrefs prefs;

    private final ActivityResultLauncher<String> pickImage = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> { if (uri != null) saveImageToInternal(uri); });

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        prefs = new UserPrefs(this);

        tvGreeting = findViewById(R.id.tvGreeting);
        tvMotivation = findViewById(R.id.tvMotivation);
        imgHeader = findViewById(R.id.imgHeader);

        refreshTexts();
        loadSavedImage();

        if (Build.VERSION.SDK_INT >= 33 &&
                checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 100);
        }

        findViewById(R.id.btnCourses).setOnClickListener(
                v -> startActivity(new Intent(this, CoursesActivity.class)));
        findViewById(R.id.btnSettings).setOnClickListener(
                v -> startActivity(new Intent(this, SettingsActivity.class)));

        imgHeader.setOnClickListener(v -> pickImage.launch("image/*"));
        Schedulers.scheduleMotivation(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshTexts();
    }

    private void refreshTexts() {
        tvGreeting.setText("¡Hola, " + prefs.getName() + "!");
        tvMotivation.setText(prefs.getMotivation());
    }

    private void saveImageToInternal(Uri uri) {
        try (InputStream in = getContentResolver().openInputStream(uri)) {
            Bitmap bmp = BitmapFactory.decodeStream(in);
            File f = new File(getFilesDir(), "header.jpg");
            try (FileOutputStream out = new FileOutputStream(f)) {
                bmp.compress(Bitmap.CompressFormat.JPEG, 90, out);
            }
            imgHeader.setImageBitmap(bmp);
        } catch (Exception e) {
            Toast.makeText(this, "Error guardando imagen", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadSavedImage() {
        File f = new File(getFilesDir(), "header.jpg");
        if (f.exists()) {
            Bitmap bmp = BitmapFactory.decodeFile(f.getAbsolutePath());
            imgHeader.setImageBitmap(bmp);
        }
    }
}
