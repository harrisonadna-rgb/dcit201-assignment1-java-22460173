// Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 3: Polymorphism (Intern)

public class Intern extends Employee {
    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);     // stipend goes to super, no calculatePay override
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}