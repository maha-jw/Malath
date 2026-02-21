package com.example.finalproject;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ManagePetsActivity extends AppCompatActivity {

    ListView listView;
    FurEverDBHelper db;
    SimpleCursorAdapter adapter;
    String mode; // Will be "EDIT" or "DELETE"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_pets);

        db = new FurEverDBHelper(this);
        listView = findViewById(R.id.lvManagePets);
        TextView tvTitle = findViewById(R.id.tvManageTitle);

        // Get the mode from the intent
        mode = getIntent().getStringExtra("MODE");

        // Update title based on mode
        if ("DELETE".equals(mode)) {
            tvTitle.setText("Tap a Pet to Delete");
        } else {
            tvTitle.setText("Tap a Pet to Edit");
        }

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        loadPets();

        // Handle clicks on the list items
        listView.setOnItemClickListener((parent, view, position, id) -> {
            int selectedPetId = (int) id; // The database ID of the clicked item

            if ("DELETE".equals(mode)) {
                confirmDelete(selectedPetId);
            } else if ("EDIT".equals(mode)) {
                // Navigate to AddPetActivity, but pass the ID so it knows to update
                Intent intent = new Intent(ManagePetsActivity.this, AddPetActivity.class);
                intent.putExtra("PET_ID", selectedPetId); // Pass ID to pre-fill data
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh list when we come back (in case a pet was edited or deleted)
        loadPets();
    }

    private void loadPets() {
        // NOTE: You might want to use getAllPetsIncludingAdopted() if admins
        // need to manage adopted pets too. currently using getAllPets (available only).
        Cursor cursor = db.getAllPets();

        String[] from = new String[]{FurEverDBHelper.COL_NAME, FurEverDBHelper.COL_LOCATION, FurEverDBHelper.COL_AGE};
        int[] to = new int[]{R.id.tvName, R.id.tvLocation, R.id.tvAge};

        adapter = new SimpleCursorAdapter(
                this,
                R.layout.item_pet_row,
                cursor,
                from,
                to,
                0);

        listView.setAdapter(adapter);
    }

    private void confirmDelete(int petId) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Pet")
                .setMessage("Are you sure you want to remove this pet from the database?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    db.deletePet(petId);
                    Toast.makeText(this, "Pet Deleted", Toast.LENGTH_SHORT).show();
                    loadPets(); // Refresh the list immediately
                })
                .setNegativeButton("No", null)
                .show();
    }
}