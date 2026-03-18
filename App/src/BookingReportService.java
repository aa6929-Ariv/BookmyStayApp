package com.bookmystay;

import java.util.List;

public class BookingReportService {

    public void printAllBookings(BookingHistory history) {
        List<Reservation> reservations = history.getAllReservations();
        if (reservations.isEmpty()) {
            System.out.println("No confirmed bookings yet.");
            return;
        }
        System.out.println("----- All Confirmed Bookings -----");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }

    public void printSummary(BookingHistory history) {
        List<Reservation> reservations = history.getAllReservations();
        double totalRevenue = 0;
        for (Reservation r : reservations) {
            totalRevenue += r.getTotalCost();
        }
        System.out.println("----- Booking Summary -----");
        System.out.println("Total Bookings: " + reservations.size());
        System.out.println("Total Revenue: ₹" + totalRevenue);
    }
}