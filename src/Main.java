/** Entry point of the Vehicle Management System. */
public class Main {

    public static void main(String[] args) {
        // 1. Create vehicles of each type
        Car car = new Car("Toyota Camry", 2022, 4, "Gasoline");
        Motorcycle moto = new Motorcycle("Harley-Davidson", 2020, true);
        Truck truck = new Truck("Volvo FH16", 2019, 25.0, 3);
        ElectricCar tesla = new ElectricCar("Tesla Model 3", 2024, 4, 75);

        // 2. Create drivers
        Driver aidar = new Driver("Aidar", "KZ-123456");
        Driver dana = new Driver("Dana", "KZ-654321");

        // 3. Assign drivers; Aidar drives two vehicles (aggregation)
        car.setDriver(aidar);
        moto.setDriver(aidar);
        truck.setDriver(dana);
        // tesla is left without a driver on purpose to show null handling

        // 4. Store all vehicles in one array of the superclass type
        Vehicle[] vehicles = {car, moto, truck, tesla};

        // 5-6. Polymorphism: each call runs the subclass's own version
        for (Vehicle v : vehicles) {
            System.out.println("----------------------------------------");
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.displayDriverInfo();
        }
        System.out.println("----------------------------------------");
    }
}
