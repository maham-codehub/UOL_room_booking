package com.example.uol_room_booking;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class RoomDetailsActivity extends AppCompatActivity {
    public static final String EXTRA_ROOM = "room_index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_details);
        Toolbar tb = findViewById(R.id.toolbar);
        tb.setTitle("Room Details");
        setSupportActionBar(tb);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        String[] room = Repo.ROOMS[getIntent().getIntExtra(EXTRA_ROOM, 0)];
        ((TextView) findViewById(R.id.tvRoom)).setText(room[0]);
        ((TextView) findViewById(R.id.tvInfo)).setText(room[1] + "\nProjector, sound system, Wi-Fi");
        findViewById(R.id.btnBookRoom).setOnClickListener(
                v -> startActivity(new Intent(this, NewBookingActivity.class)));
    }
}