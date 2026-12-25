// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 3: Polymorphism - Intern

public class Intern extends Employee {

    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    // calculatePay() is inherited, it returns the stipend
    @Override
    public String getRole() {
        return "Intern";
    }
}
