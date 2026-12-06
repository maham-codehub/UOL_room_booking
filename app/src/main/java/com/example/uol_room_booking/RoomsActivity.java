package com.example.uol_room_booking;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class RoomsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);
        Toolbar tb = findViewById(R.id.toolbar);
        tb.setTitle("Rooms");
        setSupportActionBar(tb);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ListView list = findViewById(R.id.list);
        list.setAdapter(new ArrayAdapter<String[]>(this, R.layout.row_room, Repo.ROOMS) {
            @NonNull
            @Override
            public View getView(int pos, View convert, @NonNull ViewGroup parent) {
                if (convert == null)
                    convert = LayoutInflater.from(getContext()).inflate(R.layout.row_room, parent, false);
                final String[] room = Repo.ROOMS[pos];
                ((TextView) convert.findViewById(R.id.tvRoomName)).setText(room[0]);
                ((TextView) convert.findViewById(R.id.tvRoomSeats)).setText(room[1]);
                ImageButton more = convert.findViewById(R.id.btnMore);
                more.setOnClickListener(v -> showPopup(v, room));
                return convert;
            }
        });
        list.setOnItemClickListener((p, v, pos, id) -> {
            Intent i = new Intent(this, RoomDetailsActivity.class);
            i.putExtra(RoomDetailsActivity.EXTRA_ROOM, pos);
            startActivity(i);
        });
    }

    private void showPopup(View anchor, String[] room) {
        PopupMenu popup = new PopupMenu(this, anchor);
        popup.getMenuInflater().inflate(R.menu.menu_room_popup, popup.getMenu());
        popup.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.pop_share) {
                Intent send = new Intent(Intent.ACTION_SEND);
                send.setType("text/plain");
                send.putExtra(Intent.EXTRA_TEXT, room[0] + " (" + room[1] + ")");
                startActivity(Intent.createChooser(send, "Share room details"));
            } else {
                Toast.makeText(this, "Problem reported for " + room[0], Toast.LENGTH_SHORT).show();
            }
            return true;
        });
        popup.show();
    }
}