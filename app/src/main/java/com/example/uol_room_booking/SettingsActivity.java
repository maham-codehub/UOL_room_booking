package com.example.uol_room_booking;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class SettingsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        Toolbar tb = findViewById(R.id.toolbar);
        tb.setTitle("Settings");
        setSupportActionBar(tb);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
        Switch sw = findViewById(R.id.swDefaultReminder);
        sw.setChecked(prefs.getBoolean("default_reminder", true));
        sw.setOnCheckedChangeListener((b, on) ->
                prefs.edit().putBoolean("default_reminder", on).apply());
    }
}