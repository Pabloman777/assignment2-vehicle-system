# Assignment 2: Vehicle Management System

Object-Oriented Programming: Inheritance and Abstraction (Java)

## A. Project Overview

The Vehicle Management System models a small fleet of vehicles (cars, motorcycles, trucks) and the drivers assigned to them. Each vehicle can start its engine, stop it and print its information, and each vehicle knows which driver is assigned to it.

How the OOP concepts are used:

- **Abstraction:** `Vehicle` is an `abstract` class. It cannot be instantiated and it declares the abstract methods `startEngine()` and `stopEngine()`, which every concrete vehicle must implement. It also provides the concrete method `displayInfo()`, shared by all subclasses.
- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle` and inherit `brand`, `year`, `displayInfo()` and the driver handling. `ElectricCar` extends `Car`, giving a multi-level hierarchy.
- **Composition / Aggregation:** every `Vehicle` *has a* `Driver` (a field of type `Driver`). One `Driver` object can be assigned to several vehicles: in `Main`, Aidar drives both the car and the motorcycle. The driver exists independently of the vehicles, which is aggregation.
- **Polymorphism:** all vehicles are stored in one `Vehicle[]` array, and a single loop calls `startEngine()`, `displayInfo()` and `stopEngine()`. Java runs each object's own overridden version.

## B. Class Hierarchy

![UML diagram](docs/uml-diagram.png)

```
Vehicle (abstract)
├── Car
│   └── ElectricCar   (bonus: multi-level / indirect inheritance)
├── Motorcycle
└── Truck

Vehicle ◇── Driver    (each vehicle has a driver; one driver can drive many vehicles)
```

| Class | Role | Own fields |
|---|---|---|
| `Vehicle` | Abstract superclass | `brand`, `year`, `driver` |
| `Car` | Direct subclass of `Vehicle` | `doors`, `fuelType` |
| `Motorcycle` | Direct subclass of `Vehicle` | `hasSidecar` |
| `Truck` | Direct subclass of `Vehicle` | `capacity`, `numAxles` |
| `ElectricCar` | Subclass of `Car`, indirect subclass of `Vehicle` | `batteryKwh` |
| `Driver` | Associated class | `name`, `licenseNumber` |

**Direct vs indirect inheritance:** `Car`, `Motorcycle` and `Truck` inherit *directly* from `Vehicle`. `ElectricCar` inherits *indirectly* from `Vehicle` through `Car`.

**Constructor chaining:** every subclass constructor calls `super(brand, year)` as its first statement. `ElectricCar` calls `super(brand, year, doors, "Electric")`, which runs `Car`'s constructor, which in turn calls `Vehicle`'s constructor.

**Overridden methods:**

| Method | Car | Motorcycle | Truck | ElectricCar |
|---|---|---|---|---|
| `startEngine()` | "turning the key, Gasoline engine starts" | "kick-start, engine roars" | "diesel engine warming up" | "silent start, battery 75 kWh" |
| `stopEngine()` | "engine stopped" | "engine stopped" | "air brakes set, engine stopped" | "motor off" |
| `displayInfo()` | calls `super.displayInfo()`, then adds doors and fuel | adds sidecar | adds capacity and axles | inherited from `Car` |

**Access modifiers used:**

- `protected` for `brand` and `year` in `Vehicle`: subclasses use them directly, for example in their `startEngine()` messages, while unrelated outside classes cannot.
- `private` for every subclass field (`doors`, `fuelType`, `hasSidecar`, ...) and for `Driver`'s fields, with public getters (encapsulation). `Vehicle.driver` is also `private` and is accessed through `setDriver()` and `getDriver()`.
- **default (no modifier)** for `Vehicle.hasDriver()`: only classes in the same package can call it (`Main`, `VehicleTest`).
- `public` for constructors and the methods that make up the API (`startEngine`, `displayInfo`, ...).

**Null safety:** `Vehicle.displayDriverInfo()` checks `hasDriver()` first. A vehicle with no driver (the Tesla in `Main`) prints "No driver assigned" instead of throwing a `NullPointerException`.

## C. Instructions to Compile and Run

Requires JDK 8 or newer.

```bash
cd src
javac *.java
java Main
```

Run the self-check tests:

```bash
java VehicleTest
```

## D. Screenshots

Program output (`java Main`):

![Program output](docs/screenshots/output.png)

Test output (`java VehicleTest`):

![Test output](docs/screenshots/tests.png)

## E. Testing

`VehicleTest.java` checks the testing requirements without any external library:

- each subclass on its own (fields set correctly);
- constructor chaining (`brand` and `year` are set through `super`, and `ElectricCar` chains through `Car`);
- Driver–Vehicle relationships (one driver shared by two vehicles, and a vehicle with no driver handled safely);
- the `Vehicle[]` array holds different types, and the loop calls run without errors.

## F. Reflection

Inheritance made the design much simpler. The common parts of every vehicle (brand, year, the driver reference, `displayInfo()` and the null-safe `displayDriverInfo()`) are written once in `Vehicle` and reused by every subclass. Adding a new vehicle type only means writing what is different about it. `ElectricCar` needed just one new field and two methods, because everything else came from `Car` and `Vehicle`. Making `Vehicle` abstract also guarantees that nobody creates a "generic" vehicle, and that the compiler forces every subclass to implement `startEngine()` and `stopEngine()`.

Method overriding is what lets one loop over a `Vehicle[]` array produce different behaviour for each object: a car starts with a key, a motorcycle with a kick-start and a truck warms up its diesel engine, although the loop only calls `v.startEngine()`. Overriding `displayInfo()` with a call to `super.displayInfo()` let each subclass extend the shared output instead of copying it. The main challenge with access modifiers was choosing between `protected` and `private`. `protected` fields are convenient for subclasses, but in Java they are also visible to every class in the same package, so they are less encapsulated than they look. For that reason only `brand` and `year` are `protected`, and everything else is `private` with getters. Default (package-private) access was confusing at first, because it has no keyword: `hasDriver()` works from `Main` and `VehicleTest` only because all classes share the same default package, and it would stop compiling if those classes were moved to another package.
