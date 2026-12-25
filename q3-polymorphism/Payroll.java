// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 3: Polymorphism - Payroll

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Default bonus is 10% of pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Overloaded version: percent is a number like 15 for 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold goods worth GHS %.2f", c.getName(), c.getSales());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
