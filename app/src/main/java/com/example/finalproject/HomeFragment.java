package com.example.finalproject;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {


    FurEverDBHelper db;
    ListView listView;
    SimpleCursorAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        db = new FurEverDBHelper(getActivity());
        listView = view.findViewById(R.id.petListView);

        loadPets();




        // Handle clicks
        listView.setOnItemClickListener((parent, v, position, id) -> {
            Intent intent = new Intent(getActivity(), PetDetailsActivity.class);
            intent.putExtra("PET_ID", (int) id);
            startActivity(intent);
        });

        return view;
    }


    @Override
    public void onResume() {
        super.onResume();
        loadPets();
    }

    private void loadPets() {
        Cursor cursor = db.getAllPets();

        // 1. CLEANED: We only ask for Name, Location, and Age. No Images.
        String[] from = new String[]{FurEverDBHelper.COL_NAME, FurEverDBHelper.COL_LOCATION, FurEverDBHelper.COL_AGE};

        // 2. CLEANED: We only map to the TextViews. We ignore the ImageView ID.
        int[] to = new int[]{R.id.tvName, R.id.tvLocation, R.id.tvAge};

        adapter = new SimpleCursorAdapter(getActivity(), R.layout.item_pet_row, cursor, from, to, 0);

        listView.setAdapter(adapter);
    }
}