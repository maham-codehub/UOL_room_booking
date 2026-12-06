package com.example.uol_room_booking;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public class BookingListFragment extends Fragment {

    private static final String ARG_STATUS = "status";
    private String status;
    private final List<Repo.Booking> items = new ArrayList<>();
    private ArrayAdapter<Repo.Booking> adapter;

    public static BookingListFragment newInstance(String status) {
        BookingListFragment f = new BookingListFragment();
        Bundle b = new Bundle();
        b.putString(ARG_STATUS, status);
        f.setArguments(b);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        status = getArguments().getString(ARG_STATUS);
        View root = inflater.inflate(R.layout.fragment_list, container, false);
        ListView lv = root.findViewById(R.id.list);

        adapter = new ArrayAdapter<Repo.Booking>(requireContext(),
                android.R.layout.simple_list_item_activated_2, android.R.id.text1, items) {
            @NonNull
            @Override
            public View getView(int pos, View convert, @NonNull ViewGroup parent) {
                View v = super.getView(pos, convert, parent);
                Repo.Booking b = getItem(pos);
                ((TextView) v.findViewById(android.R.id.text1)).setText(b.room);
                ((TextView) v.findViewById(android.R.id.text2)).setText(
                        b.date + " · " + b.time + " · " + b.purpose);
                return v;
            }
        };
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((p, v, pos, id) -> {
            Intent i = new Intent(getActivity(), BookingDetailsActivity.class);
            i.putExtra(BookingDetailsActivity.EXTRA_ID, items.get(pos).id);
            startActivity(i);
        });

        if (Repo.UPCOMING.equals(status)) {
            registerForContextMenu(lv);
        } else if (Repo.PAST.equals(status)) {
            lv.setChoiceMode(AbsListView.CHOICE_MODE_MULTIPLE_MODAL);
            lv.setMultiChoiceModeListener(new AbsListView.MultiChoiceModeListener() {
                @Override
                public void onItemCheckedStateChanged(ActionMode m, int pos, long id, boolean checked) {
                    m.setTitle(lv.getCheckedItemCount() + " selected");
                }
                @Override
                public boolean onCreateActionMode(ActionMode m, Menu menu) {
                    m.getMenuInflater().inflate(R.menu.menu_cab, menu);
                    return true;
                }
                @Override
                public boolean onPrepareActionMode(ActionMode m, Menu menu) { return false; }
                @Override
                public boolean onActionItemClicked(ActionMode m, MenuItem item) {
                    if (item.getItemId() == R.id.cab_delete) {
                        SparseBooleanArray checked = lv.getCheckedItemPositions();
                        List<Repo.Booking> toRemove = new ArrayList<>();
                        for (int i = 0; i < checked.size(); i++)
                            if (checked.valueAt(i)) toRemove.add(items.get(checked.keyAt(i)));
                        Repo.bookings.removeAll(toRemove);
                        reload();
                        m.finish();
                        return true;
                    }
                    return false;
                }
                @Override
                public void onDestroyActionMode(ActionMode m) { }
            });
        }
        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        reload();
    }

    private void reload() {
        items.clear();
        items.addAll(Repo.filter(status));
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v,
                                    @Nullable ContextMenu.ContextMenuInfo info) {
        requireActivity().getMenuInflater().inflate(R.menu.menu_booking_context, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null || info.position >= items.size()) return false;
        Repo.Booking b = items.get(info.position);
        if (item.getItemId() == R.id.ctx_edit) {
            Toast.makeText(getActivity(), "Edit " + b.room, Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == R.id.ctx_share) {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_TEXT, "Booking: " + b.summary());
            startActivity(Intent.createChooser(send, "Share booking"));
        }
        return true;
    }
}