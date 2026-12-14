package com.bjarvis.assistant;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private TextView statusText;
    private boolean assistantActive = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showInterface();
    }

    private void showInterface() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(32, 40, 32, 40);
        root.setBackgroundColor(Color.rgb(3, 8, 18));

        TextView title = new TextView(this);
        title.setText("B-JARVIS");
        title.setTextColor(Color.rgb(0, 190, 255));
        title.setTextSize(34);
        title.setTypeface(Typeface.create("sans-serif-light", Typeface.BOLD));
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("PERSONAL AI ASSISTANT");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(12);
        subtitle.setGravity(Gravity.CENTER);

        TextView circle = new TextView(this);
        circle.setText("J");
        circle.setTextColor(Color.rgb(0, 210, 255));
        circle.setTextSize(76);
        circle.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        circle.setGravity(Gravity.CENTER);

        GradientDrawable ring = new GradientDrawable();
        ring.setShape(GradientDrawable.OVAL);
        ring.setColor(Color.TRANSPARENT);
        ring.setStroke(4, Color.rgb(0, 170, 230));
        circle.setBackground(ring);

        LinearLayout.LayoutParams circleParams =
                new LinearLayout.LayoutParams(230, 230);
        circleParams.setMargins(0, 55, 0, 45);
        circle.setLayoutParams(circleParams);

        statusText = new TextView(this);
        statusText.setText("SYSTEM STANDBY");
        statusText.setTextColor(Color.rgb(0, 190, 255));
        statusText.setTextSize(14);
        statusText.setGravity(Gravity.CENTER);

        TextView activate = new TextView(this);
        activate.setText("INITIALISE JARVIS");
        activate.setTextColor(Color.WHITE);
        activate.setTextSize(16);
        activate.setGravity(Gravity.CENTER);

        GradientDrawable buttonBackground = new GradientDrawable();
        buttonBackground.setColor(Color.rgb(0, 75, 110));
        buttonBackground.setCornerRadius(18);
        buttonBackground.setStroke(2, Color.rgb(0, 190, 255));
        activate.setBackground(buttonBackground);
        activate.setPadding(35, 22, 35, 22);

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
        buttonParams.setMargins(0, 55, 0, 0);
        activate.setLayoutParams(buttonParams);

        activate.setOnClickListener(v -> {
            assistantActive = !assistantActive;

            if (assistantActive) {
                statusText.setText("SYSTEM ONLINE");
                activate.setText("DEACTIVATE JARVIS");
                Toast.makeText(this, "Good day, Sir.", Toast.LENGTH_SHORT).show();
            } else {
                statusText.setText("SYSTEM STANDBY");
                activate.setText("INITIALISE JARVIS");
            }
        });

        TextView footer = new TextView(this);
        footer.setText("B-JARVIS  •  VERSION 1.0");
        footer.setTextColor(Color.GRAY);
        footer.setTextSize(11);
        footer.setGravity(Gravity.CENTER);

        root.addView(title);
        root.addView(subtitle);
        root.addView(circle);
        root.addView(statusText);
        root.addView(activate);
        root.addView(footer);

        setContentView(root);
    }
}
