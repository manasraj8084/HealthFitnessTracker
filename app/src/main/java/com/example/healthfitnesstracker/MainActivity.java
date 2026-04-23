package com.example.healthfitnesstracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void openWaterTracker(View view) {
        startActivity(new Intent(this, WaterActivity.class));
    }

    public void openStepTracker(View view) {
        startActivity(new Intent(this, StepActivity.class));
    }
}