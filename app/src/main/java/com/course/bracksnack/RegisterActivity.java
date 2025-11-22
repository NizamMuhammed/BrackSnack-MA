package com.course.bracksnack; // Adjust the package name according to your project

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText ownerNameEditText;
    private EditText emailEditText;
    private EditText addressEditText;
    private EditText contactEditText;
    private EditText passwordEditText;
    private EditText rePasswordEditText;
    private Button registerButton;
    private TextView lwlogin;

    private DBHelper dbHelper; // Add DBHelper reference

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize UI elements
        ownerNameEditText = findViewById(R.id.ownerName);
        emailEditText = findViewById(R.id.email);
        addressEditText = findViewById(R.id.address);
        contactEditText = findViewById(R.id.contact);
        passwordEditText = findViewById(R.id.etPassword);
        rePasswordEditText = findViewById(R.id.etRePassword);
        registerButton = findViewById(R.id.btnReg);
        lwlogin=findViewById(R.id.loginLink);
        lwlogin.setPaintFlags(lwlogin.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        lwlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        // Initialize DBHelper
        dbHelper = new DBHelper(this);

        // Set up the Register button click listener
        registerButton.setOnClickListener(v -> handleRegistration());
    }

    private void handleRegistration() {
        // Retrieve user input
        String ownerName = ownerNameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String address = addressEditText.getText().toString().trim();
        String contact = contactEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String rePassword = rePasswordEditText.getText().toString().trim();

        // Validate input
        if (ownerName.isEmpty() || email.isEmpty() || address.isEmpty() || contact.isEmpty() || password.isEmpty() || rePassword.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(rePassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        // Insert data into the database
        boolean isInserted = dbHelper.insertData(email, password, ownerName, address, contact);
        if (isInserted) {
            Toast.makeText(this, "Registration successful", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class); // Replace with your admin activity class
            startActivity(intent);
            // Optionally, navigate to another activity here
        } else {
            Toast.makeText(this, "Registration failed", Toast.LENGTH_SHORT).show();
        }
    }
}
