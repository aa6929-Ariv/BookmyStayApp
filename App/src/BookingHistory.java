package com.bookmystay;

import java.util.ArrayList;
import java.util.List;

public class BookingHistory {

    private List<Reservation> history = new ArrayList<>();

    // Add confirmed reservation
    public void addReservation(Reservation reservation) {
        history.add(reservation);
    }

    // Retrieve all reservations
    public List<Reservation> getAllReservations() {
        return new ArrayList<>(history); // return copy to prevent modification
    }
}
