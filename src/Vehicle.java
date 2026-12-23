/**
 * Abstract superclass for every vehicle in the system.
 * It cannot be instantiated: it only defines what all vehicles share
 * (brand, year) and what each subclass must implement itself.
 */
public abstract class Vehicle {

    // protected: subclasses can read these directly (e.g. in startEngine messages)
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Abstract methods: every concrete vehicle starts/stops its engine differently
    public abstract void startEngine();

    public abstract void stopEngine();

    // Concrete method shared by all subclasses
    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }
}
