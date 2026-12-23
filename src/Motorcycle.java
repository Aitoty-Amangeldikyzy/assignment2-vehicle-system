// Tracks the sidecar option and overrides the engine start and stop methods
public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }


    public void startEngine() {
        System.out.println("Motorcycle engine started.");
    }


    public void stopEngine() {
        System.out.println("Motorcycle engine stopped. Sidecar: " + hasSidecar);
    }
}
