package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView resultTextView;
    private String currentNumber = "";
    private String operator = "";
    private double operand1 = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultTextView = findViewById(R.id.resultTextView);

        // Set click listeners for number buttons
        setNumberButtonClickListeners();

        // Set click listeners for operator buttons
        setOperatorButtonClickListeners();

        // Set click listener for clear button
        findViewById(R.id.button_clear).setOnClickListener(v -> clear());

        // Set click listener for equals button
        findViewById(R.id.button_equals).setOnClickListener(v -> calculateResult());

        // Set click listener for dot button
        findViewById(R.id.button_dot).setOnClickListener(v -> appendDot());
    }

    private void setNumberButtonClickListeners() {
        int[] numberButtonIds = {
                R.id.button_0, R.id.button_1, R.id.button_2, R.id.button_3, R.id.button_4,
                R.id.button_5, R.id.button_6, R.id.button_7, R.id.button_8, R.id.button_9
        };

        for (int id : numberButtonIds) {
            findViewById(id).setOnClickListener(v -> {
                Button button = (Button) v;
                currentNumber += button.getText().toString();
                updateResultTextView();
            });
        }
    }

    private void setOperatorButtonClickListeners() {
        int[] operatorButtonIds = {R.id.button_add, R.id.button_subtract, R.id.button_multiply, R.id.button_divide};

        for (int id : operatorButtonIds) {
            findViewById(id).setOnClickListener(v -> {
                if (currentNumber.isEmpty()) {
                    return;
                }
                Button button = (Button) v;
                operator = button.getText().toString();
                operand1 = Double.parseDouble(currentNumber);
                currentNumber = "";
            });
        }
    }

    private void clear() {
        currentNumber = "";
        operator = "";
        operand1 = 0;
        updateResultTextView();
    }

    private void calculateResult() {
        if (!currentNumber.isEmpty() && !operator.isEmpty()) {
            double operand2 = Double.parseDouble(currentNumber);
            double result = 0;

            switch (operator) {
                case "+":
                    result = operand1 + operand2;
                    break;
                case "-":
                    result = operand1 - operand2;
                    break;
                case "*":
                    result = operand1 * operand2;
                    break;
                case "/":
                    if (operand2 != 0) {
                        result = operand1 / operand2;
                    } else {
                        resultTextView.setText("Error");
                        return;
                    }
                    break;
            }

            currentNumber = String.valueOf(result);
            operator = "";
            updateResultTextView();
        }
    }

    private void appendDot() {
        if (!currentNumber.contains(".")) {
            currentNumber += ".";
            updateResultTextView();
        }
    }

    private void updateResultTextView() {
        resultTextView.setText(currentNumber);
    }
}
