package com.example.layout;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    private EditText editTextName;
    private EditText editTextDno;
    private EditText editTextDept;
    private EditText editTextContact;
    private Button buttonOpenActivity2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextName);
        editTextDno = findViewById(R.id.editTextDno);
        editTextDept = findViewById(R.id.editTextDept);
        editTextContact = findViewById(R.id.editTextContact);

        buttonOpenActivity2 = findViewById(R.id.buttonOpenActivity2);

        buttonOpenActivity2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = editTextName.getText().toString().trim();
                String dno = editTextDno.getText().toString().trim();
                String department = editTextDept.getText().toString().trim();
                String contact = editTextContact.getText().toString().trim();

                if (name.isEmpty() || dno.isEmpty()
                        || department.isEmpty() || contact.isEmpty()) {

                    Toast.makeText(
                            MainActivity.this,
                            "Please enter all details",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                Intent intent = new Intent(
                        MainActivity.this,
                        Activity2.class
                );

                intent.putExtra("NAME", name);
                intent.putExtra("DNO", dno);
                intent.putExtra("DEPARTMENT", department);
                intent.putExtra("CONTACT", contact);

                startActivity(intent);
            }
        });
    }
}