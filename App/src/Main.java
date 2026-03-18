package com.bookmystay;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookingHistory history = new BookingHistory();
        BookingReportService reportService = new BookingReportService();

        while (true) {
            System.out.println("\n=================================");
            System.out.println("      WELCOME TO BOOK MY STAY 🏨");
            System.out.println("=================================");
            System.out.println("1. Add Reservation (Simulate Booking)");
            System.out.println("2. Show Booking History (UC8)");
            System.out.println("3. Show Booking Summary (UC8)");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    simulateBooking(history, sc);
                    break;
                case 2:
                    reportService.printAllBookings(history);
                    break;
                case 3:
                    reportService.printSummary(history);
                    break;
                case 4:
                    System.out.println("Thank you for using BookMyStay!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Method to simulate booking confirmation
    public static void simulateBooking(BookingHistory history, Scanner sc) {
        System.out.print("Enter Reservation ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Guest Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int room = sc.nextInt();

        System.out.print("Enter Total Cost: ");
        double total = sc.nextDouble();
        sc.nextLine(); // clear buffer

        Reservation reservation = new Reservation(id, name, room, total);
        history.addReservation(reservation);

        System.out.println("Reservation confirmed and stored in booking history!");
    }
}