// Represents a driver who can be assigned to one or more vehicles
public class Driver {
    private final String name;
    private final String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }
    public String getName() {
        return name;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", License: " + licenseNumber);
    }
}
