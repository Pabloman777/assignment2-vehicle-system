/**
 * Bonus: multi-level inheritance (Vehicle -> Car -> ElectricCar).
 * ElectricCar inherits from Vehicle indirectly, through Car.
 */
public class ElectricCar extends Car {

    private int batteryKwh;

    public ElectricCar(String brand, int year, int doors, int batteryKwh) {
        super(brand, year, doors, "Electric"); // chains to Car, which chains to Vehicle
        this.batteryKwh = batteryKwh;
    }

    @Override
    public void startEngine() {
        System.out.println("ElectricCar " + brand + ": silent start, battery " + batteryKwh + " kWh.");
    }

    @Override
    public void stopEngine() {
        System.out.println("ElectricCar " + brand + ": motor off.");
    }

    public int getBatteryKwh() {
        return batteryKwh;
    }
}
