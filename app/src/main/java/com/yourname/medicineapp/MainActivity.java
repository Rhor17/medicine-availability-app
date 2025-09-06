package com.yourname.medicineapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText medicineSearch;
    private Button searchButton;
    private Button loginButton;
    private RadioGroup userTypeGroup;
    private RadioButton radioPatient, radioStore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initViews();

        // Set up click listeners
        setupClickListeners();
    }

    private void initViews() {
        medicineSearch = findViewById(R.id.medicine_search);
        searchButton = findViewById(R.id.search_button);
        loginButton = findViewById(R.id.login_button);
        userTypeGroup = findViewById(R.id.user_type_group);
        radioPatient = findViewById(R.id.radio_patient);
        radioStore = findViewById(R.id.radio_store);
    }

    private void setupClickListeners() {
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String medicine = medicineSearch.getText().toString().trim();
                if (!medicine.isEmpty()) {
                    searchMedicine(medicine);
                } else {
                    Toast.makeText(MainActivity.this,
                            "Please enter medicine name", Toast.LENGTH_SHORT).show();
                    medicineSearch.setError("Medicine name required");
                }
            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);

                // Pass user type to login activity
                if (radioPatient.isChecked()) {
                    intent.putExtra("user_type", "patient");
                } else {
                    intent.putExtra("user_type", "store");
                }

                startActivity(intent);
            }
        });
    }

    private void searchMedicine(String medicine) {
        Toast.makeText(this, "Searching for: " + medicine, Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(MainActivity.this, SearchActivity.class);
        intent.putExtra("medicine_name", medicine);
        startActivity(intent);
    }
}
