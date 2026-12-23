# Assignment 2: Vehicle Management System

A small Java project about inheritance and abstraction.

## A. Project Overview

This program keeps track of a few vehicles (a car, a motorcycle, a truck and an electric car) and the drivers who drive them. Every vehicle can start its engine, stop it, and print its info.

How I used the main ideas:

- **Abstraction:** `Vehicle` is an abstract class. You can't make a plain `Vehicle`, only a Car, Motorcycle, etc. It says every vehicle must have `startEngine()` and `stopEngine()`, but each vehicle writes its own version.
- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`, so they get `brand`, `year` and `displayInfo()` for free.
- **Composition / aggregation:** every vehicle has a `Driver`. One driver can have many vehicles (in `Main`, Aidar drives both the car and the motorcycle).

## B. Class Hierarchy

![UML diagram](docs/uml-diagram.png)

```
Vehicle (abstract)
├── Car
│   └── ElectricCar   (bonus, multi-level)
├── Motorcycle
└── Truck
```

- **Vehicle** is the superclass. It has `brand`, `year`, the abstract `startEngine()` / `stopEngine()`, and a normal `displayInfo()`.
- **Car** adds `doors` and `fuelType`. **Motorcycle** adds `hasSidecar`. **Truck** adds `capacity` and `numAxles`.
- **ElectricCar** extends `Car`, so it is an indirect subclass of `Vehicle`.
- Every constructor starts with `super(...)` to pass `brand` and `year` up to `Vehicle`.
- **Driver** is a separate class with `name`, `licenseNumber` and `displayDriverInfo()`.

**Overridden methods:** each subclass overrides `startEngine()` and `stopEngine()` with its own message (the truck warms up a diesel engine, the motorcycle gets kick-started, and so on). They also override `displayInfo()` to add their own details after calling `super.displayInfo()`.

**Access modifiers:**
- `protected`: `brand` and `year` in `Vehicle`, so the subclasses can use them directly.
- `private`: all the other fields, with getters where needed.
- default (no modifier): `hasDriver()` in `Vehicle`, only usable inside the package.
- `public`: constructors and the main methods.

If a vehicle has no driver, `displayDriverInfo()` just prints "No driver assigned" instead of crashing.

## C. How to Compile and Run

```
cd src
javac *.java
java Main
```

To run the tests:

```
java VehicleTest
```

## D. Screenshots

Output of `java Main`:

![Program output](docs/screenshots/output.png)

Output of `java VehicleTest`:

![Test output](docs/screenshots/tests.png)

## E. Testing

`VehicleTest.java` checks that each subclass sets its fields, that `super` passes brand and year up, that one driver can be shared by two vehicles, that a vehicle with no driver doesn't crash, and that the `Vehicle[]` array works in a loop.

## F. Reflection

Inheritance made things a lot easier. I wrote `brand`, `year` and `displayInfo()` once in `Vehicle` and every subclass just reuses them. When I added `ElectricCar` I only needed one new field and two methods, since the rest came from `Car`. Making `Vehicle` abstract also means Java forces me to write `startEngine()` and `stopEngine()` in every subclass, so I can't forget.

Overriding is what makes the loop work. I loop over one `Vehicle[]` array and call `v.startEngine()`, but each vehicle prints its own message. The hardest part was `protected` vs `private`. `protected` is handy for subclasses, but other classes in the same package can see it too, so I only used it for `brand` and `year`. The default access (no keyword) confused me at first because there is nothing to write, but it only works because all my classes are in the same package.
