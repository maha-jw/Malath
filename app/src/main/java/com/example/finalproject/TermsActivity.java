package com.example.finalproject;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

public class TermsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terms);

        ImageView btnClose = findViewById(R.id.btnClose);
        btnClose.setOnClickListener(v -> finish());

        Button btnAgree = findViewById(R.id.btnAgree);
        btnAgree.setOnClickListener(v -> {
            Toast.makeText(TermsActivity.this, "Terms Accepted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}