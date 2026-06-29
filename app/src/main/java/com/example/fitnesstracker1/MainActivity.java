package com.example.fitnesstracker1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etWorkout, etDuration;
    Button btnAdd;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etWorkout = findViewById(R.id.etWorkout);
        etDuration = findViewById(R.id.etDuration);
        btnAdd = findViewById(R.id.btnAdd);
        tvResult = findViewById(R.id.tvResult);

        btnAdd.setOnClickListener(v -> {
            String workout = etWorkout.getText().toString();
            String duration = etDuration.getText().toString();

            if (workout.isEmpty() || duration.isEmpty()) {
                tvResult.setText("Please enter all details.");
            } else {
                tvResult.setText("Workout: " + workout +
                        "\nDuration: " + duration + " minutes");
            }
        });
    }
}