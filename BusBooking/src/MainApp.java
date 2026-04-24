import services.*;
import models.User;

import java.util.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {   // 🔥 MAIN LOOP (important fix)

            System.out.println("\n===============================");
            System.out.println("1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("3. Register");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // fix

            String username;
            String password;

            // 🔹 EXIT
            if (choice == 4) {
                System.out.println("👋 Exiting program...");
                break; // ✅ safe exit
            }

            // 🔹 REGISTER (DO NOT EXIT PROGRAM)
            if (choice == 3) {
                System.out.print("Enter Username: ");
                username = sc.nextLine();

                System.out.print("Enter Password: ");
                password = sc.nextLine();

                AuthService.register(username, password);
                System.out.println("✅ Registered Successfully!");
                continue; // 🔥 go back to menu
            }

            // 🔥 LOGIN TYPE DISPLAY
            if (choice == 1) {
                System.out.println("\n🔐 ADMIN LOGIN");
                System.out.print("Admin Username: ");
            } else if (choice == 2) {
                System.out.println("\n👤 USER LOGIN");
                System.out.print("User Username: ");
            } else {
                System.out.println("❌ Invalid choice!");
                continue;
            }

            username = sc.nextLine();

            System.out.print("Password: ");
            password = sc.nextLine();

            User user = AuthService.login(username, password);

            if (user == null) {
                System.out.println("❌ Invalid Login!");
                continue; // 🔥 don't exit
            }

            // 🔥 ROLE VALIDATION
            if (choice == 1 && !user.getRole().equalsIgnoreCase("ADMIN")) {
                System.out.println("❌ Not an Admin account!");
                continue;
            }

            if (choice == 2 && !user.getRole().equalsIgnoreCase("USER")) {
                System.out.println("❌ Not a User account!");
                continue;
            }

            // 🔥 ADMIN PANEL
            if (user.getRole().equalsIgnoreCase("ADMIN")) {

                System.out.println("\n=================================");
                System.out.println("        🔐 ADMIN PANEL");
                System.out.println("=================================");
                System.out.println("Welcome: " + user.getUsername());

                AdminMenu adminMenu = new AdminMenu();
                adminMenu.showMenu(sc);

                continue; // 🔥 return to main menu after admin exit
            }

            // 🔥 USER PANEL
            System.out.println("\n=================================");
            System.out.println("        👤 USER PANEL");
            System.out.println("=================================");
            System.out.println("Welcome: " + user.getUsername());

            BusService busService = new BusService();
            BookingService bookingService = new BookingService();

            while (true) {

                System.out.println("\n========= USER MENU =========");
                System.out.println("1. View Buses");
                System.out.println("2. Book Ticket");
                System.out.println("3. View My Bookings");
                System.out.println("4. Cancel Ticket");
                System.out.println("5. Logout");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                switch (ch) {

                    case 1:
                        busService.displayBuses();
                        break;

                    case 2:
                        busService.displayBuses();

                        System.out.print("Enter Bus ID: ");
                        String busId = sc.nextLine();

                        bookingService.showAvailableSeats(busId);

                        System.out.print("How many seats: ");
                        int n = sc.nextInt();

                        List<Integer> seats = new ArrayList<>();

                        for (int i = 0; i < n; i++) {
                            System.out.print("Enter seat number " + (i + 1) + ": ");
                            seats.add(sc.nextInt());
                        }
                        sc.nextLine();

                        bookingService.bookMultipleSeats(username, busId, seats, 500);
                        break;

                    case 3:
                        bookingService.viewUserBookings(username);
                        break;

                    case 4:
                        System.out.print("Enter Booking ID: ");
                        String bookingId = sc.nextLine();

                        bookingService.cancelTicket(bookingId);
                        break;

                    case 5:
                        System.out.println("🔓 Logged out!");
                        break;

                    default:
                        System.out.println("❌ Invalid choice!");
                        continue;
                }

                if (ch == 5) break; // 🔥 logout to main menu
            }
        }

        sc.close();
    }
}