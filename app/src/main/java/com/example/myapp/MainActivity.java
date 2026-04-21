package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen 1 – Login / Welcome
 * Saves username to SharedPreferences and navigates to HomeActivity.
 * If the user is already logged in, jumps straight to Home.
 */
public class MainActivity extends AppCompatActivity {

    private SharedPrefsHelper prefs;
    private EditText etUsername, etEmail;
    private Button   btnLogin;
    private TextView tvSkip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = new SharedPrefsHelper(this);

        // Auto-login if session exists
        if (prefs.isLoggedIn()) {
            goHome();
            return;
        }

        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etEmail    = findViewById(R.id.etEmail);
        btnLogin   = findViewById(R.id.btnLogin);
        tvSkip     = findViewById(R.id.tvSkip);

        // Pre-fill if returning user
        if (!TextUtils.isEmpty(prefs.getUsername())) {
            etUsername.setText(prefs.getUsername());
            etEmail.setText(prefs.getEmail());
        }

        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String email    = etEmail.getText().toString().trim();

            if (TextUtils.isEmpty(username)) {
                etUsername.setError("Please enter a username");
                return;
            }
            if (TextUtils.isEmpty(email)) {
                etEmail.setError("Please enter an email");
                return;
            }

            // Persist user data
            prefs.setUsername(username);
            prefs.setEmail(email);
            prefs.setLoggedIn(true);

            Toast.makeText(this, "Welcome, " + username + "!", Toast.LENGTH_SHORT).show();
            goHome();
        });

        tvSkip.setOnClickListener(v -> {
            prefs.setUsername("Guest");
            prefs.setEmail("guest@example.com");
            prefs.setLoggedIn(true);
            goHome();
        });
    }

    private void goHome() {
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }
}
