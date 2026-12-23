/** A truck: direct subclass of Vehicle. */
public class Truck extends Vehicle {

    private double capacity; // tons
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year); // constructor chaining to Vehicle
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println("Truck " + brand + ": diesel engine warming up.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck " + brand + ": air brakes set, engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Type: Truck, capacity: " + capacity + " t, axles: " + numAxles);
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
