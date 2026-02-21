package com.example.finalproject;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class FaqActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faq);

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        setupFaqItem(R.id.container1, R.id.tvAnswer1, R.id.imgArrow1);
        setupFaqItem(R.id.container2, R.id.tvAnswer2, R.id.imgArrow2);
    }

    private void setupFaqItem(int containerId, int answerId, int arrowId) {
        final LinearLayout container = findViewById(containerId);
        final TextView answer = findViewById(answerId);
        final ImageView arrow = findViewById(arrowId);

        container.setOnClickListener(v -> {
            if (answer.getVisibility() == View.GONE) {
                // Expand
                answer.setVisibility(View.VISIBLE);
                arrow.setImageResource(android.R.drawable.arrow_up_float);
                container.setBackgroundResource(R.drawable.bg_faq_item_expanded);
            } else {
                // Collapse
                answer.setVisibility(View.GONE);
                arrow.setImageResource(android.R.drawable.arrow_down_float);
                container.setBackgroundResource(R.drawable.bg_faq_item_collapsed);
            }
        });
    }
}