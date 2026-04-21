package com.example.myapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen 3 – Profile
 * Lets the user edit and save their username, email, and bio to SharedPreferences.
 */
public class ProfileActivity extends AppCompatActivity {

    private SharedPrefsHelper prefs;
    private EditText etUsername, etEmail, etBio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("My Profile");
        }

        prefs      = new SharedPrefsHelper(this);
        etUsername = findViewById(R.id.etProfileUsername);
        etEmail    = findViewById(R.id.etProfileEmail);
        etBio      = findViewById(R.id.etProfileBio);

        Button btnSave   = findViewById(R.id.btnSaveProfile);
        Button btnCancel = findViewById(R.id.btnCancelProfile);

        // Populate fields with saved data
        etUsername.setText(prefs.getUsername());
        etEmail.setText(prefs.getEmail());
        etBio.setText(prefs.getBio());

        btnSave.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String email    = etEmail.getText().toString().trim();
            String bio      = etBio.getText().toString().trim();

            if (TextUtils.isEmpty(username)) {
                etUsername.setError("Username cannot be empty");
                return;
            }

            prefs.setUsername(username);
            prefs.setEmail(email);
            prefs.setBio(bio);

            Toast.makeText(this, "Profile saved!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnCancel.setOnClickListener(v -> finish());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
