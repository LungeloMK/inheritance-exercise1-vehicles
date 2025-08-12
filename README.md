# Inheritance Exercise 1: Vehicles

##  Overview
This Java project demonstrates **inheritance** by defining a base class `Vehicle` and two derived classes:  
- `Car` with passenger load  
- `Truck` with load capacity  

A test class `TestVehicle` creates instances of `Car` and `Truck` and prints their details.

---

##  Features
- Base class `Vehicle` with wheels and weight fields  
- Derived classes `Car` and `Truck` with additional fields  
- Overridden `toString` methods to display detailed information  
- Test class demonstrates object creation and output  

---

##  Technologies Used
- **Java** (JDK 8 or higher)  

---

##  Code Structure

### Vehicle.java
```java
package Inheritance.exercise1.vehicle;

public class Vehicle {
    private int wheels;
    private double weight;

    public Vehicle() { }

    public Vehicle(int wheels, double weight) {
        this.wheels = wheels;
        this.weight = weight;
    }

    public int getWheels() {
        return wheels;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Number of wheels = " + wheels + " \n" +
               "Weight of the vehicle = " + weight + " kg\n";
    }
}


