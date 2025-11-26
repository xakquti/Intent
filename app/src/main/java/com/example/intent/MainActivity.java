package com.example.intent;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    AppCompatButton button_about;
    AppCompatButton button_settings;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        button_about = findViewById(R.id.button_about);
        button_settings = findViewById(R.id.button_settings);
    }

    public void ChangeActivity(View view) {
        Intent intent1 = new Intent(MainActivity.this, AboutActivity.class);
        Intent intent2 = new Intent(MainActivity.this, SettingsActivity.class);
        if (view.getId() == R.id.button_about) {
            startActivity(intent1);
        } else if (view.getId() == R.id.button_settings) {
            startActivity(intent2);
        }
    }
}