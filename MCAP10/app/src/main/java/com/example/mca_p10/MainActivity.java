package com.example.mca_p10;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText editTextNumber;
    Button buttonGenerate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNumber = findViewById(R.id.editTextNumber);
        buttonGenerate = findViewById(R.id.buttonGenerate);

        buttonGenerate.setOnClickListener(v -> {
            String numStr = editTextNumber.getText().toString().trim();

            if (!numStr.isEmpty()) {
                try {
                    int number = Integer.parseInt(numStr);

                    if (number > 0) {
                        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                        intent.putExtra("ITEM_COUNT", number);
                        startActivity(intent);
                    } else {
                        editTextNumber.setError("Enter a positive number");
                    }
                } catch (NumberFormatException e) {
                    editTextNumber.setError("Invalid number");
                }
            } else {
                editTextNumber.setError("Please enter a number");
            }
        });
    }
}
