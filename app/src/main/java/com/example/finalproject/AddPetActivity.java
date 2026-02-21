package com.example.finalproject;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class AddPetActivity extends Activity {

    FurEverDBHelper db;
    EditText etName, etSpecies, etLocation, etAge;
    Button btnSave;
    int petId = -1; // -1 means we are creating a NEW pet

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_pet);

        db = new FurEverDBHelper(this);

        // Bind Views
        etName = findViewById(R.id.etPetName);
        etSpecies = findViewById(R.id.etPetSpecies);
        etLocation = findViewById(R.id.etPetLocation);
        etAge = findViewById(R.id.etPetAge);
        btnSave = findViewById(R.id.btnAddPet);


        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Check if we are in "EDIT MODE" (passed from ManagePetsActivity)
        if (getIntent().hasExtra("PET_ID")) {
            petId = getIntent().getIntExtra("PET_ID", -1);
            loadPetData(petId);
            btnSave.setText("Update Pet");
            // Optional: Update title text if you have a TextView for the header
        }

        // Save Button Logic
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String species = etSpecies.getText().toString().trim();
            String location = etLocation.getText().toString().trim();
            String age = etAge.getText().toString().trim();

            if(name.isEmpty() || species.isEmpty()) {
                Toast.makeText(this, "Please enter Name and Species", Toast.LENGTH_SHORT).show();
                return;
            }

            if (petId == -1) {
                // INSERT NEW
                db.addPet(name, species, location, age);
                Toast.makeText(this, "Pet Added Successfully!", Toast.LENGTH_SHORT).show();
            } else {
                // UPDATE EXISTING
                db.updatePet(petId, name, species, location, age);
                Toast.makeText(this, "Pet Updated Successfully!", Toast.LENGTH_SHORT).show();
            }
            finish(); // Close activity and go back
        });

    }

    // Pre-fill data if we are editing
    private void loadPetData(int id) {
        Cursor cursor = db.getPetById(id);
        if (cursor.moveToFirst()) {
            etName.setText(cursor.getString(cursor.getColumnIndexOrThrow(FurEverDBHelper.COL_NAME)));
            etSpecies.setText(cursor.getString(cursor.getColumnIndexOrThrow(FurEverDBHelper.COL_SPECIES)));
            etLocation.setText(cursor.getString(cursor.getColumnIndexOrThrow(FurEverDBHelper.COL_LOCATION)));
            etAge.setText(cursor.getString(cursor.getColumnIndexOrThrow(FurEverDBHelper.COL_AGE)));
        }
        cursor.close();
    }
}