package com.example.finalproject;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class InfoActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        Button btnSkip = findViewById(R.id.btnSkip);

        // Get User Name passed from Signup
        String name = getIntent().getStringExtra("USER_NAME");
        if (name != null) {
            tvWelcome.setText("Welcome to FurEver Home, " + name + "!");
        }

        // "Skip" or "Continue" button leads to Login
        btnSkip.setOnClickListener(v -> {
            Intent intent = new Intent(InfoActivity.this, LoginActivity.class);
            // Clear back stack so they can't go back to Signup
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}