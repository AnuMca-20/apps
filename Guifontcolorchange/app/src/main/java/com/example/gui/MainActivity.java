package com.example.gui;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    float font = 24;
    int i = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final TextView t1 = findViewById(R.id.textView1);

        Button b1 = findViewById(R.id.button1);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                t1.setTextSize(font);
                font = font + 4;

                if (font >= 40) {
                    font = 20;
                }
            }
        });

        Button b2 = findViewById(R.id.button2);

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                switch (i) {
                    case 1:
                        t1.setTextColor(Color.parseColor("#0000FF"));
                        i = 2;
                        break;

                    case 2:
                        t1.setTextColor(Color.parseColor("#00FF00"));
                        i = 3;
                        break;

                    case 3:
                        t1.setTextColor(Color.parseColor("#FF0000"));
                        i = 1;
                        break;
                }
            }
        });
    }
