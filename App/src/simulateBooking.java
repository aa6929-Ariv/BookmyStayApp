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
            String input = sc.nextLine();

            switch (input) {
                case "1":
                    simulateBooking(history, sc);
                    break;
                case "2":
                    reportService.printAllBookings(history);
                    break;
                case "3":
                    reportService.printSummary(history);
                    break;
                case "4":
                    System.out.println("Thank you for using BookMyStay!");
                    return;
                default:
                    System.out.println("Invalid choice! Please enter 1-4.");
            }
        }
    }

    // Safe booking input method
    public static void simulateBooking(BookingHistory history, Scanner sc) {
        System.out.print("Enter Reservation ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Guest Name: ");
        String name = sc.nextLine();

        int room = 0;
        while (true) {
            System.out.print("Enter Room Number: ");
            String roomInput = sc.nextLine();
            try {
                room = Integer.parseInt(roomInput);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }

        double total = 0;
        while (true) {
            System.out.print("Enter Total Cost: ");
            String totalInput = sc.nextLine();
            try {
                total = Double.parseDouble(totalInput);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }

        Reservation reservation = new Reservation(id, name, room, total);
        history.addReservation(reservation);

        System.out.println("Reservation confirmed and stored in booking history!");
    }
}