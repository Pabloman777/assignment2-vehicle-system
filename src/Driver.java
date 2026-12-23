/**
 * A driver. Every Vehicle holds a reference to a Driver (has-a relationship).
 * The same Driver object can be assigned to several vehicles (aggregation):
 * the driver exists independently of any single vehicle.
 */
public class Driver {

    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", license: " + licenseNumber);
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}
