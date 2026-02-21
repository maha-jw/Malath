package com.example.finalproject;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class MyPetsFragment extends Fragment {

    FurEverDBHelper db;
    ListView listView;
    TextView emptyText;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_pets, container, false);

        db = new FurEverDBHelper(getActivity());
        listView = view.findViewById(R.id.listMyPets);
        emptyText = view.findViewById(R.id.tvEmpty);

        loadMyPets();

        return view;

    }

    @Override
    public void onResume() {
        super.onResume();
        loadMyPets(); // Refresh when returning from adoption
    }

    private void loadMyPets() {
        // 1. Get logged-in User ID
        SharedPreferences prefs = getActivity().getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        int userId = prefs.getInt("USER_ID", -1);

        if (userId == -1) return; // Should not happen if logged in

        // 2. Fetch pets only for this user
        Cursor cursor = db.getMyPets(userId);

        if (cursor.getCount() == 0) {
            listView.setVisibility(View.GONE);
            emptyText.setVisibility(View.VISIBLE);
        } else {
            listView.setVisibility(View.VISIBLE);
            emptyText.setVisibility(View.GONE);

            String[] from = new String[]{FurEverDBHelper.COL_NAME, FurEverDBHelper.COL_LOCATION, FurEverDBHelper.COL_AGE};
            int[] to = new int[]{R.id.tvName, R.id.tvLocation, R.id.tvAge};

            SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                    getActivity(),
                    R.layout.item_pet_row,
                    cursor,
                    from,
                    to,
                    0);

            listView.setAdapter(adapter);
        }
    }
}