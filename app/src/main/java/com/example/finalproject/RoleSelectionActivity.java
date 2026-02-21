package com.example.finalproject;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class RoleSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        // Hide action bar for cleaner look
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        CardView cardAdmin = findViewById(R.id.cardAdmin);
        CardView cardUser = findViewById(R.id.cardUser);

        // Admin/Shelter -> Go to Login with role info
        cardAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(RoleSelectionActivity.this, LoginActivity.class);
            intent.putExtra("USER_ROLE", "admin");
            startActivity(intent);
        });

        // User/Adopter -> Go to Login with role info
        cardUser.setOnClickListener(v -> {
            Intent intent = new Intent(RoleSelectionActivity.this, LoginActivity.class);
            intent.putExtra("USER_ROLE", "user");
            startActivity(intent);
        });
    }
}