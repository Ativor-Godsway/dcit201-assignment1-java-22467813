// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 3: Polymorphism - HourlyEmployee

public class HourlyEmployee extends Employee {

    private static final double NORMAL_HOURS = 160;

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // no monthly salary, pay depends on hours
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= NORMAL_HOURS) {
            return hoursWorked * hourlyRate;
        }
        double extraHours = hoursWorked - NORMAL_HOURS;
        return NORMAL_HOURS * hourlyRate + extraHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
