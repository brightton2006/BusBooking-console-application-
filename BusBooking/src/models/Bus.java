package models;

public class Bus {
    private String busId;
    private int seats;

    public Bus(String busId, int seats) {
        this.busId = busId;
        this.seats = seats;
    }

    public String getBusId() { return busId; }
    public int getSeats() { return seats; }
}