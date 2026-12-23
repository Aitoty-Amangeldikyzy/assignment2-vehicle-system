// Adds load capacity and axle count to the shared vehicle data
public class Truck extends Vehicle {

    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public void startEngine() {
        System.out.println("Truck engine started. Capacity: " + capacity + " tons");
    }
    public void stopEngine() {
        System.out.println("Truck engine stopped. Axles: " + numAxles);
    }
}
