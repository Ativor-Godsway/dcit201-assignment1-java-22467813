// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 2: Inheritance - test program

public class VehicleTest {

    public static void main(String[] args) {
        double km = 20;

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-4521-22", 15, 3.00, "Madina - Circle"),
            new Taxi("GE-7788-23", 15.00, true),
            new IntercityBus("AS-3010-21", 50, 40.00, "STC"),
            new VipBus("GN-9009-24", 32, 60.00, "VIP Jeoun", true)
        };

        System.out.println("Fares for a " + km + " km trip");
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("   Fare: GHS %.2f%n", v.calculateFare(km));
        }

        // A taxi without A/C does not get the 20% increase
        System.out.println("--- Taxi without A/C ---");
        Taxi plainTaxi = new Taxi("GW-1122-20", 15.00, false);
        System.out.println(plainTaxi.getDetails());
        System.out.printf("   Fare: GHS %.2f%n", plainTaxi.calculateFare(km));

        System.out.println("--- Inherited getters ---");
        IntercityBus bus = new VipBus("GN-5005-24", 32, 60.00, "VIP Jeoun", false);
        System.out.println(bus.getRegistrationNumber() + ", " + bus.getCapacity()
                + " seats, " + bus.getCompany());
    }
}
