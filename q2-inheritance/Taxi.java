// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 2: Inheritance - Taxi

public class Taxi extends Vehicle {

    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare); // a taxi always has 4 seats
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20; // add 20%
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
