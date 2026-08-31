package com.example.calculator;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends Activity {

    private EditText editText1, editText2, editText3;
    private Button addButton, subbutton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText1 = findViewById(R.id.editText11);
        editText2 = findViewById(R.id.editText22);
        editText3 = findViewById(R.id.editText33);

        addButton = findViewById(R.id.addButtonn);
        subbutton = findViewById(R.id.button1);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSum();
            }
        });

        subbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSub();
            }
        });
    }

    private void calculateSum() {
        String input1 = editText1.getText().toString();
        String input2 = editText2.getText().toString();

        int number1 = Integer.parseInt(input1);
        int number2 = Integer.parseInt(input2);

        int sum = number1 + number2;

        editText3.setText(String.valueOf(sum));
    }

    private void calculateSub() {
        String input1 = editText1.getText().toString();
        String input2 = editText2.getText().toString();

        int number1 = Integer.parseInt(input1);
        int number2 = Integer.parseInt(input2);

        int difference = number1 - number2;

        editText3.setText(String.valueOf(difference));
    }
}
