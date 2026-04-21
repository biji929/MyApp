package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen 2 – Home Dashboard
 * Greets the user by name (from SharedPrefs) and provides navigation to all other screens.
 */
public class HomeActivity extends AppCompatActivity {

    private SharedPrefsHelper prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        prefs = new SharedPrefsHelper(this);
        prefs.incrementVisitCount();

        TextView tvGreeting  = findViewById(R.id.tvGreeting);
        TextView tvVisits    = findViewById(R.id.tvVisits);
        Button   btnProfile  = findViewById(R.id.btnGoProfile);
        Button   btnSettings = findViewById(R.id.btnGoSettings);
        Button   btnAbout    = findViewById(R.id.btnGoAbout);
        Button   btnLogout   = findViewById(R.id.btnLogout);

        tvGreeting.setText("Hello, " + prefs.getUsername() + "!");
        tvVisits.setText("You have visited " + prefs.getVisitCount() + " time(s).");

        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));

        btnAbout.setOnClickListener(v ->
                startActivity(new Intent(this, AboutActivity.class)));

        btnLogout.setOnClickListener(v -> {
            prefs.setLoggedIn(false);
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh greeting in case profile was updated
        TextView tvGreeting = findViewById(R.id.tvGreeting);
        tvGreeting.setText("Hello, " + prefs.getUsername() + "!");
    }
}
