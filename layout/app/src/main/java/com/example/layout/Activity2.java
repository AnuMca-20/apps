package com.example.layout;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class Activity2 extends Activity {

    private TextView textViewName;
    private TextView textViewDno;
    private TextView textViewDept;
    private TextView textViewContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2);

        textViewName = findViewById(R.id.textViewName);
        textViewDno = findViewById(R.id.textViewDno);
        textViewDept = findViewById(R.id.textViewDept);
        textViewContact = findViewById(R.id.textViewContact);

        String name = getIntent().getStringExtra("NAME");
        String dno = getIntent().getStringExtra("DNO");
        String department = getIntent().getStringExtra("DEPARTMENT");
        String contact = getIntent().getStringExtra("CONTACT");

        textViewName.setText("Name: " + name);
        textViewDno.setText("D.NO: " + dno);
        textViewDept.setText("Department: " + department);
        textViewContact.setText("Contact No: " + contact);
    }
}