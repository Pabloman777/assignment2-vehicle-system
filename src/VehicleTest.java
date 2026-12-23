/**
 * Simple self-check for the testing requirements (no JUnit needed).
 * Run with: java VehicleTest  — prints "All tests passed" or throws.
 */
public class VehicleTest {

    static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError("FAILED: " + message);
        System.out.println("PASS: " + message);
    }

    public static void main(String[] args) {
        // Each subclass independently + constructor chaining via super
        Car car = new Car("Toyota", 2022, 4, "Gasoline");
        check(car.brand.equals("Toyota") && car.year == 2022, "Car: super(brand, year) sets inherited fields");
        check(car.getDoors() == 4 && car.getFuelType().equals("Gasoline"), "Car: own fields set");

        Motorcycle moto = new Motorcycle("Honda", 2020, true);
        check(moto.brand.equals("Honda") && moto.year == 2020 && moto.hasSidecar(), "Motorcycle: fields set");

        Truck truck = new Truck("Volvo", 2019, 25.0, 3);
        check(truck.brand.equals("Volvo") && truck.getCapacity() == 25.0 && truck.getNumAxles() == 3, "Truck: fields set");

        ElectricCar ev = new ElectricCar("Tesla", 2024, 4, 75);
        check(ev instanceof Car && ev instanceof Vehicle, "ElectricCar: indirect inheritance from Vehicle");
        check(ev.getFuelType().equals("Electric"), "ElectricCar: chained through Car constructor");

        // Driver-Vehicle relationships
        Driver d = new Driver("Aidar", "KZ-1");
        car.setDriver(d);
        moto.setDriver(d);
        check(car.getDriver() == d && moto.getDriver() == d, "One driver shared by two vehicles (aggregation)");
        check(!truck.hasDriver(), "Vehicle without driver is handled (null)");
        truck.displayDriverInfo(); // must not throw

        // Array of mixed types + loop calls run without errors
        Vehicle[] vehicles = {car, moto, truck, ev};
        check(vehicles[0] instanceof Car && vehicles[1] instanceof Motorcycle
                && vehicles[2] instanceof Truck && vehicles[3] instanceof ElectricCar, "Array stores different types");
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
        }
        check(true, "Loop over Vehicle[] ran without errors");

        System.out.println("All tests passed");
    }
}
