package com.example.mca_p2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editUserId, editPassword;
    Button btnLogin;
    TextView txtResult;

    final String correctUserId = "admin";
    final String correctPassword = "1234";

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind views
        editUserId = findViewById(R.id.userIdInput);
        editPassword = findViewById(R.id.passwordInput);
        btnLogin = findViewById(R.id.loginButton);
        txtResult = findViewById(R.id.resultText);

        // Login button logic
        btnLogin.setOnClickListener(v -> {
            String userId = editUserId.getText().toString().trim();
            String password = editPassword.getText().toString().trim();

            if (userId.isEmpty() || password.isEmpty()) {
                txtResult.setText("Please enter User ID and Password");
                txtResult.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
                return;
            }

            if (userId.equals(correctUserId) && password.equals(correctPassword)) {
                txtResult.setText("Login Successful");
                txtResult.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                Toast.makeText(this, "Welcome, Admin!", Toast.LENGTH_SHORT).show();
            } else {
                txtResult.setText("Invalid User ID or Password");
                txtResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            }
        });
    }
}
