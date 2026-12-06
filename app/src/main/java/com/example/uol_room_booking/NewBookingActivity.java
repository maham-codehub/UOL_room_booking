package com.example.uol_room_booking;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NewBookingActivity extends AppCompatActivity {

    private EditText etName, etSap, etEmail, etPhone, etAttendees, etNotes;
    private Spinner spPurpose;
    private RadioGroup rgRoom;
    private CheckBox cbProjector, cbSound, cbVideo, cbMarkers;
    private Switch swRemind;
    private Button btnDate, btnTime;
    private String date, time;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_booking);
        Toolbar tb = findViewById(R.id.toolbar);
        tb.setTitle("New Booking");
        setSupportActionBar(tb);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        etName = findViewById(R.id.etName);
        etSap = findViewById(R.id.etSap);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etAttendees = findViewById(R.id.etAttendees);
        etNotes = findViewById(R.id.etNotes);
        spPurpose = findViewById(R.id.spPurpose);
        rgRoom = findViewById(R.id.rgRoom);
        cbProjector = findViewById(R.id.cbProjector);
        cbSound = findViewById(R.id.cbSound);
        cbVideo = findViewById(R.id.cbVideo);
        cbMarkers = findViewById(R.id.cbMarkers);
        swRemind = findViewById(R.id.swRemind);
        btnDate = findViewById(R.id.btnDate);
        btnTime = findViewById(R.id.btnTime);

        swRemind.setChecked(getSharedPreferences("settings", MODE_PRIVATE)
                .getBoolean("default_reminder", true));

        spPurpose.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Class", "Seminar", "Workshop", "Society meeting", "Interview"}));

        findViewById(R.id.btnBook).setOnClickListener(v -> book());
    }

    /** android:onClick handlers declared in the layout. */
    public void showDatePicker(View v) {
        new DatePickerFragment().show(getSupportFragmentManager(), "datePicker");
    }

    public void showTimePicker(View v) {
        new TimePickerFragment().show(getSupportFragmentManager(), "timePicker");
    }

    /** Called by DatePickerFragment.onDateSet(). Month is 0-based. */
    public void processDatePickerResult(int year, int month, int day) {
        date = String.format(Locale.US, "%02d/%02d/%d", day, month + 1, year);
        btnDate.setText("Date: " + date);
    }

    /** Called by TimePickerFragment.onTimeSet(). */
    public void processTimePickerResult(int hour, int minute) {
        time = String.format(Locale.US, "%02d:%02d", hour, minute);
        btnTime.setText("Start time: " + time);
    }

    private boolean missing(EditText field, String message) {
        if (field.getText().toString().trim().isEmpty()) {
            field.setError(message);
            field.requestFocus();           // focus the first empty field
            return true;
        }
        return false;
    }

    private void book() {
        if (missing(etName, "Enter the organiser's name")) return;
        if (missing(etSap, "Enter SAP ID")) return;
        if (missing(etEmail, "Enter email")) return;
        if (!Patterns.EMAIL_ADDRESS.matcher(etEmail.getText().toString().trim()).matches()) {
            etEmail.setError("Invalid email");
            etEmail.requestFocus();
            return;
        }
        if (missing(etPhone, "Enter mobile number")) return;
        if (date == null) { Toast.makeText(this, "Pick a date", Toast.LENGTH_SHORT).show(); return; }
        if (time == null) { Toast.makeText(this, "Pick a start time", Toast.LENGTH_SHORT).show(); return; }
        if (missing(etAttendees, "Enter attendees")) return;

        int attendees = Integer.parseInt(etAttendees.getText().toString().trim());
        if (attendees < 10 || attendees > 200) {
            etAttendees.setError("Must be between 10 and 200");
            etAttendees.requestFocus();
            return;
        }

        RadioButton rb = findViewById(rgRoom.getCheckedRadioButtonId());
        List<String> equipment = new ArrayList<>();
        if (cbProjector.isChecked()) equipment.add("Projector");
        if (cbSound.isChecked()) equipment.add("Sound system");
        if (cbVideo.isChecked()) equipment.add("Video-conferencing kit");
        if (cbMarkers.isChecked()) equipment.add("Whiteboard markers");

        Repo.add(rb.getText().toString(), date, time, spPurpose.getSelectedItem().toString(),
                attendees, etName.getText().toString().trim(),
                equipment.isEmpty() ? "None" : String.join(", ", equipment), Repo.UPCOMING);

        Toast.makeText(this, "Room booked!", Toast.LENGTH_SHORT).show();
        finish();
    }
}