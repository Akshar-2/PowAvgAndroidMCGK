package com.example.powavg;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

public class SecondActivity extends AppCompatActivity {

    TextView tvPower, tvAverage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvPower = findViewById(R.id.tvPower);
        tvAverage = findViewById(R.id.tvAverage);

        Intent intent = getIntent();
        String strNum1 = intent.getStringExtra("num1");
        String strNum2 = intent.getStringExtra("num2");

        if (strNum1 == null || strNum2 == null) {
            Toast.makeText(this, "Error: Missing input values", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        try {
            double n1 = Double.parseDouble(strNum1);
            double n2 = Double.parseDouble(strNum2);

            // Power = n1 ^ n2
            double power = Math.pow(n1, n2);
            // Average = (n1 + n2) / 2
            double avg = (n1 + n2) / 2;

            tvPower.setText("Power (" + n1 + " ^ " + n2 + ") = " + power);
            tvAverage.setText("Average = " + avg);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Error: Invalid number format", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}