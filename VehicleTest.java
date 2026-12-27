/*
 * Name: Pamela Bonsu Saamah Osei
 * Student ID: 22439571
 * Question: Q2 - Inheritance
 */

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 2.50, "Circle - Madina"),
            new Taxi("GW-4021-25", 5.00, true),
            new IntercityBus("GC-8820-24", 49, 15.00, "STC"),
            new VipBus("GT-9910-26", 35, 20.00, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;

        for (Vehicle v : fleet) {
            double fare = v.calculateFare(distanceKm);
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), fare);
        }
    }
}

