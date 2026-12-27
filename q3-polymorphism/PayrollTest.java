// Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 3: Polymorphism (PayrollTest)

import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4500.00),
            new HourlyEmployee("Kofi Boateng", "H001", 20.00, 180),
            new CommissionEmployee("Esi Owusu", "C001", 2000.00, 30000.00, 0.05),
            new Intern("Yaw Darko", "I001")
        };

        System.out.println("=== STAFF ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println();
        System.out.printf(Locale.US, "Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "Bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf(Locale.US, "Bonus (15%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        System.out.println();
        System.out.println("=== DESCRIPTIONS ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}