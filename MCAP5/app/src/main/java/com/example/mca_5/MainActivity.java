package com.example.mca_5;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


/** @noinspection ALL*/
public class MainActivity extends AppCompatActivity {
    private TextView textViewCounter;

    private int counter = 0;
    private boolean isRunning = false;

    private final Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        textViewCounter = findViewById(R.id.textViewCounter);
        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop = findViewById(R.id.btnStop);

        // Start button logic
        btnStart.setOnClickListener(v -> {
            if (!isRunning) {
                isRunning = true;
                startCountingThread();
            }
        });

        // Stop button logic
        btnStop.setOnClickListener(v -> isRunning = false);
    }

    private void startCountingThread() {
        // Update UI using Handler
        // Sleep for 1 second
        Thread countingThread = new Thread(() -> {
            while (isRunning) {
                counter++;

                // Update UI using Handler
                handler.post(() -> textViewCounter.setText(String.valueOf(counter)));

                try {
                    Thread.sleep(1000); // Sleep for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        countingThread.start();
    }
}






