package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen 4 – Settings
 * Demonstrates toggle switches persisted via SharedPreferences.
 * Includes a "Clear Data" button that resets all saved preferences.
 */
public class SettingsActivity extends AppCompatActivity {

    private SharedPrefsHelper prefs;
    private Switch switchNotif, switchDark;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Settings");
        }

        prefs        = new SharedPrefsHelper(this);
        switchNotif  = findViewById(R.id.switchNotifications);
        switchDark   = findViewById(R.id.switchDarkMode);
        Button btnClear = findViewById(R.id.btnClearData);
        Button btnSaveSettings = findViewById(R.id.btnSaveSettings);

        // Load current preferences
        switchNotif.setChecked(prefs.isNotificationsEnabled());
        switchDark.setChecked(prefs.isDarkMode());

        switchNotif.setOnCheckedChangeListener((CompoundButton cb, boolean isChecked) ->
                prefs.setNotificationsEnabled(isChecked));

        switchDark.setOnCheckedChangeListener((CompoundButton cb, boolean isChecked) ->
                prefs.setDarkMode(isChecked));

        btnSaveSettings.setOnClickListener(v -> {
            Toast.makeText(this, "Settings saved!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnClear.setOnClickListener(v -> {
            prefs.clearAll();
            switchNotif.setChecked(true);
            switchDark.setChecked(false);
            Toast.makeText(this, "All data cleared. You will be logged out.", Toast.LENGTH_LONG).show();
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
