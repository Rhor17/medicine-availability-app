package com.yourname.medicineapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private TextView loginTitle;
    private EditText usernameField, passwordField;
    private Button loginBtn, signupBtn;
    private String userType;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Get user type from intent
        userType = getIntent().getStringExtra("user_type");

        // Initialize shared preferences for session management
        sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);

        initViews();
        setupUI();
        setupClickListeners();
    }

    private void initViews() {
        loginTitle = findViewById(R.id.login_title);
        usernameField = findViewById(R.id.username_field);
        passwordField = findViewById(R.id.password_field);
        loginBtn = findViewById(R.id.login_btn);
        signupBtn = findViewById(R.id.signup_btn);
    }

    private void setupUI() {
        if ("store".equals(userType)) {
            loginTitle.setText("Store Owner Login");
        } else {
            loginTitle.setText("Patient Login");
        }
    }

    private void setupClickListeners() {
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameField.getText().toString().trim();
                String password = passwordField.getText().toString().trim();

                if (validateInputs(username, password)) {
                    performLogin(username, password);
                }
            }
        });

        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this,
                        "Signup feature coming soon!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean validateInputs(String username, String password) {
        boolean isValid = true;

        if (username.isEmpty()) {
            usernameField.setError("Username required");
            isValid = false;
        } else if (username.length() < 3) {
            usernameField.setError("Username must be at least 3 characters");
            isValid = false;
        }

        if (password.isEmpty()) {
            passwordField.setError("Password required");
            isValid = false;
        } else if (password.length() < 4) {
            passwordField.setError("Password must be at least 4 characters");
            isValid = false;
        }

        return isValid;
    }

    private void performLogin(String username, String password) {
        // Demo authentication - replace with real database check
        boolean loginSuccess = false;

        if ("patient".equals(userType) && "patient1".equals(username) && "pass123".equals(password)) {
            loginSuccess = true;
        } else if ("store".equals(userType) && "store1".equals(username) && "store123".equals(password)) {
            loginSuccess = true;
        }

        if (loginSuccess) {
            // Save user session
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("username", username);
            editor.putString("user_type", userType);
            editor.putBoolean("is_logged_in", true);
            editor.apply();

            Toast.makeText(this, "Login Successful! Welcome " + username, Toast.LENGTH_SHORT).show();

            // Navigate based on user type
            if ("store".equals(userType)) {
                Toast.makeText(this, "Store Dashboard coming soon!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Patient Dashboard coming soon!", Toast.LENGTH_SHORT).show();
            }

            finish(); // Close login activity
        } else {
            Toast.makeText(this, "Invalid credentials. Please try again.",
                    Toast.LENGTH_SHORT).show();
            passwordField.setText(""); // Clear password field
        }
    }
}
