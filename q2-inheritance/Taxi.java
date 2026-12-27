// Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 2: Inheritance (Taxi)

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);          // a taxi always has capacity 4
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);     // normal Vehicle fare
        if (airConditioned) {
            fare = fare * 1.20;                    // +20% for A/C
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}