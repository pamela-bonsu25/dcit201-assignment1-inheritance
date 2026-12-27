/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: Q2 - Inheritance
 */

public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration number is required.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }
        if (baseFare < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative.");
        }
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}