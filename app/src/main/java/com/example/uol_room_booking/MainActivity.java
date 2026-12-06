package com.example.uol_room_booking;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.navigation.NavigationView;

import java.util.List;

public class MainActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawer;
    private TextView cardNext;
    private int nextBookingId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle("UOL_room_booking");
        setSupportActionBar(toolbar);

        drawer = findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView nav = findViewById(R.id.nav_view);
        nav.setNavigationItemSelectedListener(this);

        cardNext = findViewById(R.id.cardNext);
        cardNext.setOnClickListener(v -> {
            if (nextBookingId == -1) return;
            // Opens Booking Details directly from Home
            Intent i = new Intent(this, BookingDetailsActivity.class);
            i.putExtra(BookingDetailsActivity.EXTRA_ID, nextBookingId);
            startActivity(i);
        });

        String[] names = new String[Repo.ROOMS.length];
        for (int i = 0; i < names.length; i++) names[i] = Repo.ROOMS[i][0] + "  ·  " + Repo.ROOMS[i][1];
        ListView rooms = findViewById(R.id.listRooms);
        rooms.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names));
        rooms.setOnItemClickListener((p, v, pos, id) -> {
            Intent i = new Intent(this, RoomDetailsActivity.class);
            i.putExtra(RoomDetailsActivity.EXTRA_ROOM, pos);
            startActivity(i);
        });

        ExtendedFloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v -> startActivity(new Intent(this, NewBookingActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Repo.Booking> upcoming = Repo.filter(Repo.UPCOMING);
        if (upcoming.isEmpty()) {
            nextBookingId = -1;
            cardNext.setText("No upcoming bookings");
        } else {
            Repo.Booking b = upcoming.get(0);
            nextBookingId = b.id;
            cardNext.setText("YOUR NEXT BOOKING\n" + b.summary());
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_rooms) startActivity(new Intent(this, RoomsActivity.class));
        else if (id == R.id.nav_bookings) startActivity(new Intent(this, MyBookingsActivity.class));
        else if (id == R.id.nav_new) startActivity(new Intent(this, NewBookingActivity.class));
        else if (id == R.id.nav_settings) startActivity(new Intent(this, SettingsActivity.class));
        else if (id == R.id.nav_help) Toast.makeText(this, "Help", Toast.LENGTH_SHORT).show();
        drawer.closeDrawers();
        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawer.isDrawerOpen(GravityCompat.START)) drawer.closeDrawers();
        else super.onBackPressed();
    }
}