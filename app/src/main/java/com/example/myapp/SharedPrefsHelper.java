package com.example.myapp;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Helper class for all SharedPreferences operations.
 * Centralizes read/write logic so every Activity uses the same keys.
 */
public class SharedPrefsHelper {

    private static final String PREFS_NAME   = "MyAppPrefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_EMAIL    = "email";
    private static final String KEY_BIO      = "bio";
    private static final String KEY_NOTIF    = "notifications_enabled";
    private static final String KEY_DARKMODE = "dark_mode";
    private static final String KEY_LOGGED   = "is_logged_in";
    private static final String KEY_VISIT    = "visit_count";

    private final SharedPreferences prefs;

    public SharedPrefsHelper(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // --- Login state ---
    public boolean isLoggedIn()              { return prefs.getBoolean(KEY_LOGGED, false); }
    public void    setLoggedIn(boolean v)    { prefs.edit().putBoolean(KEY_LOGGED, v).apply(); }

    // --- User info ---
    public String  getUsername()             { return prefs.getString(KEY_USERNAME, ""); }
    public void    setUsername(String v)     { prefs.edit().putString(KEY_USERNAME, v).apply(); }

    public String  getEmail()                { return prefs.getString(KEY_EMAIL, ""); }
    public void    setEmail(String v)        { prefs.edit().putString(KEY_EMAIL, v).apply(); }

    public String  getBio()                  { return prefs.getString(KEY_BIO, ""); }
    public void    setBio(String v)          { prefs.edit().putString(KEY_BIO, v).apply(); }

    // --- Settings ---
    public boolean isNotificationsEnabled()       { return prefs.getBoolean(KEY_NOTIF, true); }
    public void    setNotificationsEnabled(boolean v) { prefs.edit().putBoolean(KEY_NOTIF, v).apply(); }

    public boolean isDarkMode()              { return prefs.getBoolean(KEY_DARKMODE, false); }
    public void    setDarkMode(boolean v)    { prefs.edit().putBoolean(KEY_DARKMODE, v).apply(); }

    // --- Visit counter ---
    public int  getVisitCount()              { return prefs.getInt(KEY_VISIT, 0); }
    public void incrementVisitCount()        { prefs.edit().putInt(KEY_VISIT, getVisitCount() + 1).apply(); }

    // --- Clear all ---
    public void clearAll()                   { prefs.edit().clear().apply(); }
}
