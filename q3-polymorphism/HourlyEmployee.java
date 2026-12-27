// Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 3: Polymorphism (HourlyEmployee)

public class HourlyEmployee extends Employee {
    private static final double REGULAR_HOURS = 160;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= REGULAR_HOURS) {
            return hoursWorked * hourlyRate;
        }
        double overtimeHours = hoursWorked - REGULAR_HOURS;
        return REGULAR_HOURS * hourlyRate + overtimeHours * hourlyRate * OVERTIME_MULTIPLIER;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}