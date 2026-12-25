// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 2: Inheritance - Trotro

public class Trotro extends Vehicle {

    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    // Trotros use a cheaper rate per km
    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
