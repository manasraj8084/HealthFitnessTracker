package com.example.healthfitnesstracker;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WaterActivity extends AppCompatActivity {

    int count = 0;
    TextView waterText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_water);

        waterText = findViewById(R.id.waterText);

        // Load saved data
        SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        count = prefs.getInt("water", 0);
        waterText.setText("Glasses: " + count);
    }

    public void addWater(View view) {
        count++;
        waterText.setText("Glasses: " + count);

        // Save data
        SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        prefs.edit().putInt("water", count).apply();
    }

    public void resetWater(View view) {
        count = 0;
        waterText.setText("Glasses: 0");

        SharedPreferences prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        prefs.edit().putInt("water", count).apply();
    }
}