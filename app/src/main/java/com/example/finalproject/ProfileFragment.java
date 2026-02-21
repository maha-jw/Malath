package com.example.finalproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ProfileFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Inside onViewCreated...
        Button btnLogout = view.findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            // 1. Clear the "Saved Login" (SharedPreferences)
            android.content.SharedPreferences prefs = getActivity().getSharedPreferences("UserSession", android.content.Context.MODE_PRIVATE);
            prefs.edit().clear().apply();

            // 2. Go back to Login Activity
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            // This flag clears the history so they can't click "Back" to return to the profile
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        // --- FIX: Make "See All" switch to the "My Pets" tab ---
        TextView tvSeeAll = view.findViewById(R.id.tvSeeAllPets);
        tvSeeAll.setOnClickListener(v -> {
            if (getActivity() != null) {
                // Find the navigation bar in the Main Activity
                BottomNavigationView nav = getActivity().findViewById(R.id.bottom_navigation);
                if (nav != null) {
                    // Programmatically click the "My Pets" tab
                    nav.setSelectedItemId(R.id.nav_mypets);
                }
            }
        });

        // --- Settings Buttons ---
        Button btnTerms = view.findViewById(R.id.btnTerms);
        btnTerms.setOnClickListener(v -> startActivity(new Intent(getActivity(), TermsActivity.class)));

        Button btnContact = view.findViewById(R.id.btnContact);
        btnContact.setOnClickListener(v -> startActivity(new Intent(getActivity(), ContactUsActivity.class)));

        Button btnFaq = view.findViewById(R.id.btnFaq);
        btnFaq.setOnClickListener(v -> startActivity(new Intent(getActivity(), FaqActivity.class)));

        // --- Log Out (Clear Session) ---
        Button btnRate = view.findViewById(R.id.btnRate); // Assuming this is the last button, or add a specific Logout button
        btnRate.setOnClickListener(v -> {
            // Optional: Add your Rating Dialog here if you want
            RateAppDialogFragment dialog = new RateAppDialogFragment();
            dialog.show(getParentFragmentManager(), "RateDialog");
        });
    }
}