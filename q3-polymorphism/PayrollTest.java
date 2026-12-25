// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 3: Polymorphism - test program

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "S001", 4500),
            new HourlyEmployee("Kwame Asante", "S002", 20, 170),
            new CommissionEmployee("Efua Addo", "S003", 2000, 30000, 0.05),
            new Intern("Yaw Darko", "S004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("--- Total payroll ---");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("With 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // 160 hours or less gets no overtime: 160 x 20 = 3200
        System.out.println("--- Hourly worker with no overtime ---");
        System.out.println(new HourlyEmployee("Kojo Mensah", "S005", 20, 160));
    }
}
