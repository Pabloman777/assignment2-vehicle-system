/** A motorcycle: direct subclass of Vehicle. */
public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year); // constructor chaining to Vehicle
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle " + brand + ": kick-start, engine roars.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + brand + ": engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Type: Motorcycle, sidecar: " + (hasSidecar ? "yes" : "no"));
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }
}
