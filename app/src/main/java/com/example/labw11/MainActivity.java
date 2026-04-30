package com.example.labw11;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Get references to UI elements
        TextView textViewMessage = findViewById(R.id.textViewMessage);
        Button buttonClick = findViewById(R.id.buttonClick);

        // Set button click event
        buttonClick.setOnClickListener(v -> {
            textViewMessage.setText("Git Hub - Week 11 Lab Exercise");
        });
    }
}
