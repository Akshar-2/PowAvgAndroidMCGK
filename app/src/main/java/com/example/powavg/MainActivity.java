package com.example.powavg;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = etNum1.getText().toString();
                String s2 = etNum2.getText().toString();

                if(s1.isEmpty() || s2.isEmpty()){
                    Toast.makeText(MainActivity.this, "Enter Both Numbers", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Second Activity
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("num1", s1);
                intent.putExtra("num2", s2);
                startActivity(intent);
            }
        });
    }
}