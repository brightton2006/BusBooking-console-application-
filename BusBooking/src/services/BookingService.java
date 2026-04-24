package services;

import models.Booking;
import models.Bus;
import utils.FileUtil;

import java.util.*;

public class BookingService {

    private static final String FILE = "data/bookings.txt";

    // 🔹 Generate Booking ID
    private String generateBookingId(int seat) {
        return "B" + System.currentTimeMillis() + seat;
    }

    // 🔹 Book Multiple Seats
    public void bookMultipleSeats(String username, String busId, List<Integer> seats, double pricePerSeat) {

        BusService bs = new BusService();
        Bus bus = bs.getBusById(busId);

        if (bus == null) {
            System.out.println("❌ Bus not found!");
            return;
        }

        // Get already booked seats
        List<String> data = FileUtil.readFile(FILE);
        Set<Integer> bookedSeats = new HashSet<>();

        for (String line : data) {
            Booking b = Booking.fromFileString(line);

            if (b.getBusId().equals(busId) && b.getStatus().equals("BOOKED")) {
                bookedSeats.add(b.getSeatNumber());
            }
        }

        // Validate seats
        for (int seat : seats) {
            if (seat <= 0 || seat > bus.getSeats()) {
                System.out.println("❌ Invalid seat: " + seat);
                return;
            }
            if (bookedSeats.contains(seat)) {
                System.out.println("❌ Seat already booked: " + seat);
                return;
            }
        }

        double totalAmount = 0;

        // Book all seats
        for (int seat : seats) {
            String bookingId = generateBookingId(seat);

            Booking booking = new Booking(
                    bookingId,
                    username,
                    busId,
                    seat,
                    pricePerSeat,
                    "BOOKED"
            );

            FileUtil.writeToFile(FILE, booking.toFileString());
            totalAmount += pricePerSeat;
        }

        System.out.println("✅ All seats booked successfully!");
        System.out.println("Total Amount: " + totalAmount);

        // Payment
        PaymentService ps = new PaymentService();
        ps.pay(totalAmount);
    }

    // 🔹 View User Bookings
    public void viewUserBookings(String username) {

        List<String> data = FileUtil.readFile(FILE);

        System.out.println("\n📄 Your Bookings:");

        for (String line : data) {
            Booking b = Booking.fromFileString(line);

            if (b.getUsername().equals(username)) {
                b.display();
            }
        }
    }

    // 🔹 Cancel Booking
    public void cancelTicket(String bookingId) {

        List<String> data = FileUtil.readFile(FILE);
        List<String> updated = new ArrayList<>();

        boolean found = false;
        double refundAmount = 0;

        for (String line : data) {
            Booking b = Booking.fromFileString(line);

            if (b.getBookingId().equals(bookingId) && b.getStatus().equals("BOOKED")) {
                b.setStatus("CANCELLED");
                refundAmount = b.getAmount();
                found = true;

                System.out.println("❌ Booking Cancelled!");
                b.display();
            }

            updated.add(b.toFileString());
        }

        // Rewrite file
        FileUtil.rewriteFile(FILE, updated);

        // Refund
        if (found) {
            RefundService rs = new RefundService();
            rs.refund(refundAmount);
        } else {
            System.out.println("⚠ Booking not found or already cancelled");
        }
    }

    // 🔹 View All Bookings (Admin)
    public void viewAllBookings() {

        List<String> data = FileUtil.readFile(FILE);

        System.out.println("\n📊 All Bookings:");

        for (String line : data) {
            Booking b = Booking.fromFileString(line);
            b.display();
        }
    }

    // 🔹 Show Seat Availability (IMPORTANT FEATURE)
    public void showAvailableSeats(String busId) {

        BusService bs = new BusService();
        Bus bus = bs.getBusById(busId);

        if (bus == null) {
            System.out.println("❌ Bus not found!");
            return;
        }

        List<String> data = FileUtil.readFile(FILE);
        Set<Integer> bookedSeats = new HashSet<>();

        for (String line : data) {
            Booking b = Booking.fromFileString(line);

            if (b.getBusId().equals(busId) && b.getStatus().equals("BOOKED")) {
                bookedSeats.add(b.getSeatNumber());
            }
        }

        System.out.println("\n🪑 Seat Layout (X = Booked):");

        for (int i = 1; i <= bus.getSeats(); i++) {
            if (bookedSeats.contains(i)) {
                System.out.print("[X] ");
            } else {
                System.out.print("[" + i + "] ");
            }

            if (i % 4 == 0) System.out.println(); // 4 seats per row
        }
    }
}