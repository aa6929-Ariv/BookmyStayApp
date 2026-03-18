package com.bookmystay;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("   WELCOME TO BOOK MY STAY 🏨");
        System.out.println("=================================");

        System.out.println("1. Add Add-On Services (UC7)");
        System.out.println("2. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                runUseCase7();
                break;
            case 2:
                System.out.println("Thank you for using BookMyStay!");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void runUseCase7() {
        Scanner sc = new Scanner(System.in);
        com.bookmystay.AddOnServiceManager manager = new AddOnServiceManager();

        System.out.print("Enter Reservation ID: ");
        String reservationId = sc.nextLine();

        while (true) {
            System.out.println("\nSelect Service:");
            System.out.println("1. WiFi - ₹200");
            System.out.println("2. Breakfast - ₹500");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 3) break;

            AddOnService service = null;
            switch (choice) {
                case 1:
                    service = new AddOnService("S1", "WiFi", 200);
                    break;
                case 2:
                    service = new AddOnService("S2", "Breakfast", 500);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    continue;
            }

            manager.addService(reservationId, service);
            System.out.println(service.getServiceName() + " added!");
        }

        double total = manager.calculateServiceCost(reservationId);
        System.out.println("Total Add-On Cost: ₹" + total);
    }
}
