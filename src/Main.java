// Creates vehicles, assigns drivers and runs each one in a loop
public class Main {
    public static void main(String[] args) {
        Driver first = new Driver("Aigerim", "KZ12345");
        Driver second = new Driver("Daniyar", "KZ67890");

        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);

        car.setDriver(first);
        motorcycle.setDriver(first);
        truck.setDriver(second);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.showDriver();
            System.out.println();
        }
    }
}
