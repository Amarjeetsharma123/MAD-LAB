package com.example.mca_p10;



import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {
    LinearLayout linearLayout;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        linearLayout = findViewById(R.id.linearLayout);

        int count = getIntent().getIntExtra("ITEM_COUNT", 0);

        // Dynamically add TextViews
        for (int i = 1; i <= count; i++) {
            TextView textView = new TextView(this);
            textView.setText("Item " + i);
            textView.setTextSize(18);
            textView.setPadding(20, 20, 20, 20);

            // Layout params with margin
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 10, 0, 10);
            textView.setLayoutParams(params);

            // Optional background
            textView.setBackgroundResource(android.R.drawable.edit_text);

            linearLayout.addView(textView);
        }
    }
}

