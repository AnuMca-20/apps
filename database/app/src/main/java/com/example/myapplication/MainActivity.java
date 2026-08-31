package com.example.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etRegisterNo, etDepartment;
    Button btnAdd, btnView, btnUpdate, btnDelete;
    TextView tvResult;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Connect XML components
        etName = findViewById(R.id.etName);
        etRegisterNo = findViewById(R.id.etRegisterNo);
        etDepartment = findViewById(R.id.etDepartment);

        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        tvResult = findViewById(R.id.tvResult);

        // Create database helper
        databaseHelper = new DatabaseHelper(this);


        // =========================
        // ADD STUDENT
        // =========================

        btnAdd.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String regno = etRegisterNo.getText().toString().trim();
            String department = etDepartment.getText().toString().trim();

            if (name.isEmpty() ||
                    regno.isEmpty() ||
                    department.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Please enter all details",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            boolean result = databaseHelper.addStudent(
                    name,
                    regno,
                    department
            );

            if (result) {

                Toast.makeText(
                        MainActivity.this,
                        "Student Added Successfully",
                        Toast.LENGTH_SHORT
                ).show();

                clearFields();

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "Register Number already exists",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });


        // =========================
        // VIEW STUDENTS
        // =========================

        btnView.setOnClickListener(v -> {

            Cursor cursor = databaseHelper.getStudents();

            StringBuilder data = new StringBuilder();

            if (cursor.getCount() == 0) {

                tvResult.setText("No student records found");

            } else {

                while (cursor.moveToNext()) {

                    data.append("ID: ")
                            .append(cursor.getInt(0))
                            .append("\n");

                    data.append("Name: ")
                            .append(cursor.getString(1))
                            .append("\n");

                    data.append("Register No: ")
                            .append(cursor.getString(2))
                            .append("\n");

                    data.append("Department: ")
                            .append(cursor.getString(3))
                            .append("\n");

                    data.append("----------------------\n");
                }

                tvResult.setText(data.toString());
            }

            cursor.close();
        });


        // =========================
        // UPDATE STUDENT
        // =========================

        btnUpdate.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String regno = etRegisterNo.getText().toString().trim();
            String department = etDepartment.getText().toString().trim();

            if (name.isEmpty() ||
                    regno.isEmpty() ||
                    department.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Please enter all details",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            boolean result = databaseHelper.updateStudent(
                    name,
                    regno,
                    department
            );

            if (result) {

                Toast.makeText(
                        MainActivity.this,
                        "Student Updated Successfully",
                        Toast.LENGTH_SHORT
                ).show();

                clearFields();

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "Student Not Found",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });


        // =========================
        // DELETE STUDENT
        // =========================

        btnDelete.setOnClickListener(v -> {

            String regno = etRegisterNo.getText().toString().trim();

            if (regno.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Enter Register Number",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            boolean result = databaseHelper.deleteStudent(regno);

            if (result) {

                Toast.makeText(
                        MainActivity.this,
                        "Student Deleted Successfully",
                        Toast.LENGTH_SHORT
                ).show();

                clearFields();

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "Student Not Found",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }


    // =========================
    // CLEAR FIELDS
    // =========================

    private void clearFields() {

        etName.setText("");
        etRegisterNo.setText("");
        etDepartment.setText("");
    }
}