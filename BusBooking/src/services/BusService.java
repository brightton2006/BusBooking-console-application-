package services;

import models.Bus;
import utils.FileUtil;

import java.util.*;

public class BusService {

    private static final String FILE = "data/buses.txt";

    // 🔹 Add Bus (Real-time + Duplicate check)
    public void addBus(String busId, int seats) {

        List<String> buses = FileUtil.readFile(FILE);

        // ❌ Prevent duplicate bus
        for (String line : buses) {
            String[] data = line.split(",");
            if (data[0].equalsIgnoreCase(busId)) {
                System.out.println("❌ Bus already exists!");
                return;
            }
        }

        FileUtil.writeToFile(FILE, busId + "," + seats);
        System.out.println("✅ Bus added successfully!");
    }

    // 🔹 Get all buses (ALWAYS latest from file)
    public List<Bus> getAllBuses() {

        List<String> data = FileUtil.readFile(FILE);
        List<Bus> buses = new ArrayList<>();

        for (String line : data) {
            String[] d = line.split(",");
            buses.add(new Bus(d[0], Integer.parseInt(d[1])));
        }

        return buses;
    }

    // 🔹 Display buses (real-time)
    public void displayBuses() {

        List<Bus> buses = getAllBuses();

        if (buses.isEmpty()) {
            System.out.println("⚠ No buses available!");
            return;
        }

        System.out.println("\n🚌 Available Buses:");
        for (Bus b : buses) {
            System.out.println("Bus ID: " + b.getBusId() + " | Seats: " + b.getSeats());
        }
    }

    // 🔹 Get bus by ID
    public Bus getBusById(String busId) {

        List<Bus> buses = getAllBuses();

        for (Bus b : buses) {
            if (b.getBusId().equalsIgnoreCase(busId)) {
                return b;
            }
        }
        return null;
    }
}