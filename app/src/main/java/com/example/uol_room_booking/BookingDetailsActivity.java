package com.example.uol_room_booking;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class BookingDetailsActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "booking_id";
    private Repo.Booking booking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_details);
        Toolbar tb = findViewById(R.id.toolbar);
        tb.setTitle("Booking Details");
        setSupportActionBar(tb);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true); // shows the Up (←) arrow

        booking = Repo.byId(getIntent().getIntExtra(EXTRA_ID, -1));
        if (booking == null) { finish(); return; }

        ((TextView) findViewById(R.id.tvTitle)).setText(booking.room + "  [" + booking.status + "]");
        ((TextView) findViewById(R.id.tvBody)).setText(
                "Date: " + booking.date + "\nTime: " + booking.time +
                        "\nPurpose: " + booking.purpose + "\nAttendees: " + booking.attendees +
                        "\nEquipment: " + booking.equipment + "\nOrganiser: " + booking.organiser);

        View cancel = findViewById(R.id.btnCancel);
        if (!Repo.UPCOMING.equals(booking.status)) cancel.setVisibility(View.GONE);
        cancel.setOnClickListener(v -> confirmCancel());
    }

    private void confirmCancel() {
        new AlertDialog.Builder(this)
                .setTitle("Cancel booking?")
                .setMessage(booking.room + ", " + booking.date + " " + booking.time +
                        " will be released. This cannot be undone.")
                .setPositiveButton("Yes, cancel", (dialog, which) -> {
                    booking.status = Repo.CANCELLED;
                    finish();
                })
                .setNegativeButton("Keep booking", (dialog, which) -> dialog.dismiss())
                .show();
    }
}