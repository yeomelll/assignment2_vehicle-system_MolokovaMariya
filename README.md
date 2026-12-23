# Assignment 2: Object-Oriented Vehicle Management System

## A. Project Overview
My project is a Java console program that works with vehicles and drivers. It uses an abstract superclass (`Vehicle`), subclasses (`Car`, `ElectricCar`, `Motorcycle`, `Truck`), a `Driver` class, and `Main`. The program creates vehicles, assigns drivers (including sharing one driver across multiple vehicles and handling `null`), runs engine start/stop actions, prints vehicle and driver info in a loop, and demonstrates inheritance, multi-level inheritance, method overriding, abstraction, composition, and aggregation.

## B. Class Descriptions

### Vehicle (abstract)
- **Fields:** `protected` `brand`, `year`; `private` `driver`
- **Constructor:** `Vehicle(brand, year)` initializes brand and year
- **Methods:**
  - `startEngine()` and `stopEngine()` (abstract)
  - `displayInfo()` (concrete)
  - `setDriver(Driver)` / `getDriver()` with safe `null` handling

### Car, ElectricCar, Motorcycle, Truck
- **`Car` (extends `Vehicle`):** adds `doors`, `fuelType`; calls `super(brand, year)` and overrides engine/info behavior
- **`ElectricCar` (extends `Car`):** multi-level inheritance; adds `batteryKWh` and overrides electric motor start/stop
- **`Motorcycle` (extends `Vehicle`):** adds `hasSidecar`; calls `super(brand, year)` and overrides engine/info behavior
- **`Truck` (extends `Vehicle`):** adds `capacity`, `numAxles`; calls `super(brand, year)` and overrides diesel engine behavior

### Driver
- **Fields (private):** `name`, `licenseNumber`
- **Methods:** `displayDriverInfo()` prints driver details
- **Association:** each vehicle holds a `Driver` reference (composition/association), and one driver can be assigned to multiple vehicles (aggregation)

### Main
Creates `Toyota` (`Car`), `Yamaha` (`Motorcycle`), `KamAZ` (`Truck`), and `Tesla` (`ElectricCar`), assigns `Aliya Sadykova` and `Daniyar Omarov`, stores them in a `Vehicle[]` array, and prints their actions and driver info in a loop.

## C. How to Compile and Run
    cd src
    javac *.java
    java Main

## D. Screenshots
![Program output 1](docs/screenshots/output.png)
![Program output 2](docs/screenshots/output2.png)

## E. Reflection
While doing this project, I learned how to use abstract classes, `super`, method overriding, and multi-level inheritance in Java. I also practiced `protected` and `private` access modifiers and working with arrays of superclass objects. The hardest part was dealing with Git branches and merging in IntelliJ IDEA, especially when switching between `main` and `feature/*` branches, but keeping everything in `src` and checking `README.md` preview helped finish the assignment cleanly.
