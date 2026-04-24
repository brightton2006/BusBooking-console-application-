package models;

public class Booking {
    private String bookingId;
    private String username;
    private String busId;
    private int seatNumber;
    private double amount;
    private String status; // BOOKED / CANCELLED

    // Constructor
    public Booking(String bookingId, String username, String busId, int seatNumber, double amount, String status) {
        this.bookingId = bookingId;
        this.username = username;
        this.busId = busId;
        this.seatNumber = seatNumber;
        this.amount = amount;
        this.status = status;
    }

    // Getters
    public String getBookingId() { return bookingId; }
    public String getUsername() { return username; }
    public String getBusId() { return busId; }
    public int getSeatNumber() { return seatNumber; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }

    // Setter for status (for cancel/refund)
    public void setStatus(String status) {
        this.status = status;
    }

    // Convert object → file string
    public String toFileString() {
        return bookingId + "," + username + "," + busId + "," + seatNumber + "," + amount + "," + status;
    }

    // Convert file string → object
    public static Booking fromFileString(String line) {
        String[] data = line.split(",");

        return new Booking(
            data[0],                      // bookingId
            data[1],                      // username
            data[2],                      // busId
            Integer.parseInt(data[3]),    // seatNumber
            Double.parseDouble(data[4]),  // amount
            data[5]                       // status
        );
    }

    // Display booking details
    public void display() {
        System.out.println("----- Booking Details -----");
        System.out.println("Booking ID : " + bookingId);
        System.out.println("User       : " + username);
        System.out.println("Bus ID     : " + busId);
        System.out.println("Seat No    : " + seatNumber);
        System.out.println("Amount     : " + amount);
        System.out.println("Status     : " + status);
    }
}