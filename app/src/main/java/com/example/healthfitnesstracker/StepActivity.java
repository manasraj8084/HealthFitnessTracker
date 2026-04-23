package com.example.healthfitnesstracker;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StepActivity extends AppCompatActivity {

    int steps = 0;
    TextView stepText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_step);

        stepText = findViewById(R.id.stepText);
    }

    public void addStep(View view) {
        steps += 100;
        stepText.setText("Steps: " + steps);
    }
}