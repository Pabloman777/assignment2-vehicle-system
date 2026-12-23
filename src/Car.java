/** A car: direct subclass of Vehicle. */
public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // constructor chaining to Vehicle
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car " + brand + ": turning the key, " + fuelType + " engine starts.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + ": engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // reuse the superclass output, then add car details
        System.out.println("  Type: Car, doors: " + doors + ", fuel: " + fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}
