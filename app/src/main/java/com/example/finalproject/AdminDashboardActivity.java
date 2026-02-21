package com.example.finalproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class AdminDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        CardView cardAdd = findViewById(R.id.cardAddPet);
        CardView cardEdit = findViewById(R.id.cardEditPet);
        CardView cardDelete = findViewById(R.id.cardDeletePet);
        Button btnLogout = findViewById(R.id.btnLogout);

        // 1. ADD PET: Go directly to the form
        cardAdd.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, AddPetActivity.class);
            startActivity(intent);
        });

        // 2. EDIT PET: Go to List -> Select Pet -> Edit
        cardEdit.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, ManagePetsActivity.class);
            intent.putExtra("MODE", "EDIT");
            startActivity(intent);
        });

        // 3. DELETE PET: Go to List -> Select Pet -> Delete
        cardDelete.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, ManagePetsActivity.class);
            intent.putExtra("MODE", "DELETE");
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminDashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();


        });
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
    }
}