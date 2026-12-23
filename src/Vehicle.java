// Stores brand and year, and requires subclasses to define engine behavior
public abstract class Vehicle {

    private String brand;
    protected int year;

    
    
    private Driver driver;
    public void setDriver(Driver driver) {
        this.driver = driver;
    }
    void showDriver() {
        if (driver == null) {
            System.out.println("No driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}
