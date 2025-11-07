package com.example.mca_4;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    RelativeLayout rootLayout;
    TextView colorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rootLayout = findViewById(R.id.root_layout);
        colorText = findViewById(R.id.color_text);

        // Custom toolbar setup
        Toolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.color_menu, menu);
        return true;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.color_red) {
            rootLayout.setBackgroundColor(Color.RED);
            colorText.setText("Red");
        } else if (id == R.id.color_green) {
            rootLayout.setBackgroundColor(Color.GREEN);
            colorText.setText("Green");
        } else if (id == R.id.color_blue) {
            rootLayout.setBackgroundColor(Color.BLUE);
            colorText.setText("Blue");
        } else if (id == R.id.color_yellow) {
            rootLayout.setBackgroundColor(Color.YELLOW);
            colorText.setText("Yellow");
        }
        return true;
    }
}
