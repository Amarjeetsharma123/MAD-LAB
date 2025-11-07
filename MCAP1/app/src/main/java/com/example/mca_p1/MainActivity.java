package com.example.mca_p1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.graphics.Color;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.name).setBackgroundColor(Color.BLUE);
        findViewById(R.id.qualification).setBackgroundColor(Color.YELLOW);
        findViewById(R.id.contact).setBackgroundColor(Color.RED);
        findViewById(R.id.email).setBackgroundColor(Color.GREEN);
        findViewById(R.id.address).setBackgroundColor(Color.GREEN);
    }
}