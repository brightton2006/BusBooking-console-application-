package services;

import java.util.Scanner;

public class AdminMenu {

    private BusService busService = new BusService();
    private BookingService bookingService = new BookingService();
    private PaymentViewService paymentViewService = new PaymentViewService();

    public void showMenu(Scanner sc) {

        while (true) {
            System.out.println("\n========= ADMIN DASHBOARD =========");
            System.out.println("1. Add Bus");
            System.out.println("2. View Buses");
            System.out.println("3. View Bookings");
            System.out.println("4. View Payments");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine(); // 🔥 fix

            switch (ch) {

                // 🔹 ADD BUS
                case 1:
                    System.out.print("Enter Bus ID: ");
                    String busId = sc.nextLine().trim().toUpperCase();

                    if (busId.isEmpty()) {
                        System.out.println("❌ Bus ID cannot be empty!");
                        break;
                    }

                    System.out.print("Enter total seats: ");
                    int seats = sc.nextInt();
                    sc.nextLine();

                    if (seats <= 0) {
                        System.out.println("❌ Invalid seat count!");
                        break;
                    }

                    busService.addBus(busId, seats);
                    break;

                // 🔹 VIEW BUSES
                case 2:
                    busService.displayBuses();
                    break;

                // 🔹 VIEW BOOKINGS
                case 3:
                    bookingService.viewAllBookings();
                    break;

                // 🔹 VIEW PAYMENTS (NEW FEATURE)
                case 4:
                    paymentViewService.viewAllPayments();
                    break;

                // 🔹 EXIT
                case 5:
                    System.out.println("👋 Exiting Admin Panel...");
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}