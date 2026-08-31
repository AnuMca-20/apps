package com.example.calc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;

    private double firstValue = 0;
    private String operator = "";
    private boolean newNumber = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tv_display);

        int[] numberButtons = {
                R.id.btn_0, R.id.btn_1, R.id.btn_2,
                R.id.btn_3, R.id.btn_4, R.id.btn_5,
                R.id.btn_6, R.id.btn_7, R.id.btn_8,
                R.id.btn_9
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(v -> {
                Button button = (Button) v;

                if (newNumber || tvDisplay.getText().toString().equals("0")) {
                    tvDisplay.setText(button.getText().toString());
                    newNumber = false;
                } else {
                    tvDisplay.append(button.getText().toString());
                }
            });
        }

        findViewById(R.id.btn_add).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btn_sub).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btn_mul).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btn_div).setOnClickListener(v -> setOperator("/"));

        findViewById(R.id.btn_equal).setOnClickListener(v -> calculate());

        findViewById(R.id.btn_clear).setOnClickListener(v -> {
            tvDisplay.setText("0");
            firstValue = 0;
            operator = "";
            newNumber = true;
        });
    }

    private void setOperator(String op) {
        firstValue = Double.parseDouble(
                tvDisplay.getText().toString()
        );

        operator = op;
        newNumber = true;
    }

    private void calculate() {

        if (operator.isEmpty()) {
            return;
        }

        double secondValue = Double.parseDouble(
                tvDisplay.getText().toString()
        );

        double result = 0;

        switch (operator) {

            case "+":
                result = firstValue + secondValue;
                break;

            case "-":
                result = firstValue - secondValue;
                break;

            case "*":
                result = firstValue * secondValue;
                break;

            case "/":
                if (secondValue == 0) {
                    Toast.makeText(
                            this,
                            "Cannot divide by zero",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                result = firstValue / secondValue;
                break;
        }

        tvDisplay.setText(String.valueOf(result));

        operator = "";
        newNumber = true;
    }
}