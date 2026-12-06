package com.example.uol_room_booking;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

public class MyBookingsActivity extends AppCompatActivity {

    private static final String[] TITLES = {Repo.UPCOMING, Repo.PAST, Repo.CANCELLED};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);
        Toolbar tb = findViewById(R.id.toolbar);
        tb.setTitle("My Bookings");
        setSupportActionBar(tb);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ViewPager pager = findViewById(R.id.pager);
        pager.setAdapter(new BookingsPagerAdapter(getSupportFragmentManager()));
        TabLayout tabs = findViewById(R.id.tabs);
        tabs.setupWithViewPager(pager);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_my_bookings, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_new) {
            startActivity(new Intent(this, NewBookingActivity.class));
        } else if (id == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
        } else if (id == R.id.action_refresh) {
            recreate();
        } else if (id == R.id.action_search || id == R.id.action_filter || id == R.id.action_help) {
            Toast.makeText(this, item.getTitle(), Toast.LENGTH_SHORT).show();
        } else {
            return super.onOptionsItemSelected(item); // handles Up (android.R.id.home)
        }
        return true;
    }

    /** One Fragment per tab. */
    private static class BookingsPagerAdapter extends FragmentPagerAdapter {
        BookingsPagerAdapter(FragmentManager fm) {
            super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        }
        @NonNull @Override public Fragment getItem(int position) {
            return BookingListFragment.newInstance(TITLES[position]);
        }
        @Override public int getCount() { return TITLES.length; }
        @Override public CharSequence getPageTitle(int position) { return TITLES[position]; }
    }
}