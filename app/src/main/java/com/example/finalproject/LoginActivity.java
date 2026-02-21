package com.example.finalproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private boolean isPasswordVisible = false;
    FurEverDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new FurEverDBHelper(this);

        // Find Views
        EditText etLoginInput = findViewById(R.id.etUsername);
        EditText etPass = findViewById(R.id.etPassword);
        ImageView ivPasswordToggle = findViewById(R.id.ivPasswordToggle);
        TextView tvForgotPassword = findViewById(R.id.tvForgotPassword);
        TextView tvSignup = findViewById(R.id.tvSignup);
        Button btnLogin = findViewById(R.id.btnLogin);

        // Social Buttons
        Button btnGoogle = findViewById(R.id.btnGoogle);
        Button btnFacebook = findViewById(R.id.btnFacebook);

        // --- SOCIAL LOGIN LOGIC (Open External Links) ---
        btnGoogle.setOnClickListener(v -> {
            // Opens the Google Signup page in the browser
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com/signup"));
            startActivity(intent);
        });

        btnFacebook.setOnClickListener(v -> {
            // Opens the Facebook Registration page in the browser
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/r.php"));
            startActivity(intent);
        });

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // --- EXISTING LOGIC ---

        // Password Visibility
        ivPasswordToggle.setOnClickListener(v -> {
            if (isPasswordVisible) {
                etPass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                ivPasswordToggle.setAlpha(0.5f);
            } else {
                etPass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                ivPasswordToggle.setAlpha(1.0f);
            }
            etPass.setSelection(etPass.getText().length());
            isPasswordVisible = !isPasswordVisible;
        });

        // Forgot Password
        tvForgotPassword.setOnClickListener(v ->
                Toast.makeText(LoginActivity.this, "Reset link sent to email", Toast.LENGTH_SHORT).show()
        );

        // Signup
        tvSignup.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
            startActivity(intent);
        });

        // Standard Login
        btnLogin.setOnClickListener(v -> {
            String loginInput = etLoginInput.getText().toString().trim();
            String pass = etPass.getText().toString().trim();

            if (loginInput.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter username/email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Admin Check
            if (loginInput.equals("admin") && pass.equals("1234")) {
                startActivity(new Intent(this, AdminDashboardActivity.class));
                finish();
                return;
            }

            // DB Check
            if (db.checkUserLogin(loginInput, pass)) {
                loginUser(loginInput);
            } else {
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Helper method to handle saving session and navigating
    private void loginUser(String usernameOrEmail) {
        int userId = db.getUserId(usernameOrEmail);

        // Save Session
        SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("USER_ID", userId);
        editor.putString("USERNAME", usernameOrEmail);
        editor.apply();

        // Go to Home
        Toast.makeText(this, "Welcome " + usernameOrEmail + "!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}