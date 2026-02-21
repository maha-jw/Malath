package com.example.finalproject;

// 1. ADD THESE IMPORTS AT THE TOP
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;

public class PetDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_details); // Ensure this matches your XML name

        Button btnContact = findViewById(R.id.btnContact);

        btnContact.setOnClickListener(v -> {
            showContactOptions();
        });
    }

    // ---------------------------------------------------------

    // 4. PASTE THE HELPER METHOD HERE (Outside of onCreate, but inside the class)
    private void showContactOptions() {
        String[] options = {"Open Phone", "Open SMS", "Open Email"};

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Contact Method");
        builder.setItems(options, (dialog, which) -> {
            if (which == 0) {
                // Call
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                startActivity(callIntent);
            } else if (which == 1) {
                // SMS
                Intent smsIntent = new Intent(Intent.ACTION_MAIN);
                smsIntent.addCategory(Intent.CATEGORY_APP_MESSAGING);
                startActivity(smsIntent);
            } else if (which == 2) {
                // Email
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:"));
                startActivity(emailIntent);
            }
        });
        builder.show();
    }

} // End of Class