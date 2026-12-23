# assignment2-vehicle-system
# Vehicle Management System

## Project Overview
This project is a simple Vehicle Management System. The main goal is to show how OOP concepts like inheritance, abstraction, method overriding, composition, and aggregation work together in a real example.

In this program, there is a base `Vehicle` class and three specific types of vehicles (`Car`, `Motorcycle`, and `Truck`) that inherit from it. Each vehicle can also have a `Driver` assigned to it, and one driver can drive more than one vehicle.

## Class Hierarchy
- **Vehicle (abstract class)** — the parent class. It stores the common fields (`brand`, `year`) and a `Driver` reference. It has two abstract methods (`startEngine()` and `stopEngine()`) that subclasses must implement, and two regular methods (`displayInfo()` and `showDriver()`).
- **Car (extends Vehicle)** — adds `doors` and `fuelType`. Uses `super(brand, year)` in its constructor and overrides `startEngine()` and `stopEngine()`.
- **Motorcycle (extends Vehicle)** — adds `hasSidecar`. Uses `super(brand, year)` and overrides the engine methods.
- **Truck (extends Vehicle)** — adds `capacity` and `numAxles`. Uses `super(brand, year)` and overrides the engine methods to show load capacity and axles.
- **Driver** — stores `name` and `licenseNumber` and prints them with `displayDriverInfo()`.
- **Main** — creates two drivers (Aigerim and Daniyar) and three vehicles, assigns the drivers (Aigerim drives both the car and the motorcycle), puts all vehicles into a `Vehicle[]` array, and loops through them to call their methods.

**Access modifiers used:**
- `private` is used for fields that belong only to one class (like `brand`, `doors`, `capacity`, `driver`, `name`) so they are kept encapsulated.
- `protected` is used for `year` in `Vehicle` so subclasses can access it directly if needed.
- Default (no modifier) is used for `showDriver()` in `Vehicle` so classes in the same package can call it.
 When running Main, the program prints:
Car engine started.
Brand: Toyota, Year: 2020
Car engine stopped.
Driver: Aigerim, License: KZ12345

Motorcycle engine started.
Brand: Yamaha, Year: 2022
Motorcycle engine stopped.
Driver: Aigerim, License: KZ12345

Truck engine started. Capacity: 12.5 tons
Brand: Volvo, Year: 2018
Truck engine stopped. Axles: 3
Driver: Daniyar, License: KZ67890

Reflection

Using inheritance made the code much cleaner and shorter. Instead of writing brand, year, displayInfo(), and the driver logic in every single vehicle class, I put all of that in Vehicle and let Car, Motorcycle, and Truck reuse it. Method overriding also made it easy to customize what each vehicle prints when starting or stopping its engine, all while storing them together in one Vehicle[] array and running them in a single loop.

```bash
javac *.java
java Main
