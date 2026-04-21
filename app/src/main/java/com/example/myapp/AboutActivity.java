package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen 5 – About
 * Shows app info and a summary of the user's stored SharedPreferences data.
 */
public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("About");
        }

        SharedPrefsHelper prefs = new SharedPrefsHelper(this);

        TextView tvUserSummary = findViewById(R.id.tvUserSummary);
        Button   btnBack       = findViewById(R.id.btnAboutBack);

        // Display a summary of all saved SharedPreferences for demo purposes
        String summary =
                "Username   : " + prefs.getUsername() + "\n" +
                "Email      : " + prefs.getEmail() + "\n" +
                "Bio        : " + (prefs.getBio().isEmpty() ? "(none)" : prefs.getBio()) + "\n" +
                "Visits     : " + prefs.getVisitCount() + "\n" +
                "Notifications: " + (prefs.isNotificationsEnabled() ? "On" : "Off") + "\n" +
                "Dark mode  : " + (prefs.isDarkMode() ? "On" : "Off");

        tvUserSummary.setText(summary);

        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
