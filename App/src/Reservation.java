package com.bookmystay;

public class Reservation {
    private String reservationId;
    private String guestName;
    private int roomNumber;
    private double totalCost;

    public Reservation(String reservationId, String guestName, int roomNumber, double totalCost) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.totalCost = totalCost;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public int getRoomNumber() { return roomNumber; }
    public double getTotalCost() { return totalCost; }

    @Override
    public String toString() {
        return "Reservation{" +
                "ID='" + reservationId + '\'' +
                ", Guest='" + guestName + '\'' +
                ", Room=" + roomNumber +
                ", Total=" + totalCost +
                '}';
    }
}
