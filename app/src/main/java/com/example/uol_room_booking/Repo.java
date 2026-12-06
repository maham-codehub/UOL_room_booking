package com.example.uol_room_booking;

import java.util.ArrayList;
import java.util.List;

/** In-memory data store (a real app would use Room/SQLite or a backend). */
public class Repo {

    public static class Booking {
        public int id;
        public String room, date, time, purpose, organiser, equipment, status;
        public int attendees;

        public Booking(int id, String room, String date, String time, String purpose,
                       int attendees, String organiser, String equipment, String status) {
            this.id = id; this.room = room; this.date = date; this.time = time;
            this.purpose = purpose; this.attendees = attendees; this.organiser = organiser;
            this.equipment = equipment; this.status = status;
        }

        public String summary() {
            return room + "\n" + date + " · " + time + "\n" + purpose + " · " + attendees + " attendees";
        }
    }

    public static final String UPCOMING = "Upcoming", PAST = "Past", CANCELLED = "Cancelled";

    public static final String[][] ROOMS = {
            {"Seminar Hall A", "120 seats"}, {"Computer Lab 102", "40 seats"},
            {"Meeting Room 3", "12 seats"}, {"Seminar Hall B", "80 seats"}};

    public static final List<Booking> bookings = new ArrayList<>();
    private static int nextId = 1;

    static {
        add("Seminar Hall A", "Thu, 19 Nov 2026", "10:00 AM", "Workshop", 60, "Ayesha Khan", "Projector, Sound system", UPCOMING);
        add("Meeting Room 3", "Mon, 23 Nov 2026", "2:00 PM", "Society meeting", 12, "Ayesha Khan", "Whiteboard markers", UPCOMING);
        add("Computer Lab 102", "Wed, 25 Nov 2026", "9:00 AM", "Class", 38, "Ayesha Khan", "Projector", UPCOMING);
        add("Seminar Hall B", "Tue, 3 Nov 2026", "11:00 AM", "Seminar", 75, "Ayesha Khan", "Sound system", PAST);
        add("Meeting Room 3", "Mon, 26 Oct 2026", "1:00 PM", "Interview", 10, "Ayesha Khan", "None", PAST);
        add("Computer Lab 102", "Fri, 30 Oct 2026", "9:00 AM", "Class", 30, "Ayesha Khan", "Projector", CANCELLED);
    }

    public static Booking add(String room, String date, String time, String purpose, int attendees,
                              String organiser, String equipment, String status) {
        Booking b = new Booking(nextId++, room, date, time, purpose, attendees, organiser, equipment, status);
        bookings.add(b);
        return b;
    }

    public static List<Booking> filter(String status) {
        List<Booking> out = new ArrayList<>();
        for (Booking b : bookings) if (b.status.equals(status)) out.add(b);
        return out;
    }

    public static Booking byId(int id) {
        for (Booking b : bookings) if (b.id == id) return b;
        return null;
    }
}