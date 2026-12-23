/**
 * Abstract superclass for every vehicle in the system.
 * It cannot be instantiated: it only defines what all vehicles share
 * (brand, year, a driver) and what each subclass must implement itself.
 */
public abstract class Vehicle {

    // protected: subclasses can read these directly (e.g. in startEngine messages)
    protected String brand;
    protected int year;

    // private: subclasses must go through setDriver()/getDriver()
    private Driver driver;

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

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    // default (package-private) access: only classes in the same package may call it
    boolean hasDriver() {
        return driver != null;
    }

    // Safe null handling: a vehicle without a driver prints a message instead of crashing
    public void displayDriverInfo() {
        if (hasDriver()) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned to " + brand);
        }
    }
}
