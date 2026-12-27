// Name: Erica | Student ID: 22475184 | Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Vehicle("GW-1001-24", 5, 10.0),
                new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
                new Taxi("GT-4410-24", 8.0, true),
                new IntercityBus("GC-8820-24", 49, 25.0, "STC"),
                new VipBus("GV-9001-24", 40, 35.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | %.0f km Fare: GHS %.2f%n",
                    v.getDetails(), distanceKm, v.calculateFare(distanceKm));
        }
    }
}