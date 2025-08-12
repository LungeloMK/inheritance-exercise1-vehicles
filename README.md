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


### Car.java
```java
package Inheritance.exercise1.car;

import Inheritance.exercise1.vehicle.Vehicle;

public class Car extends Vehicle {
    private int passengerLoad;

    public Car() {
        super();
        passengerLoad = 0;
    }

    public Car(int passengerLoad, int wheels, double weight) {
        super(wheels, weight);
        this.passengerLoad = passengerLoad;
    }

    public int getPassengerLoad() {
        return passengerLoad;
    }

    @Override
    public String toString() {
        return super.toString() +
               "Number of passengers = " + passengerLoad + "\n";
    }
}

Truck.java

package Inheritance.exercise1.truck;

import Inheritance.exercise1.vehicle.Vehicle;

public class Truck extends Vehicle {
    private double loadCapacity;

    public Truck() {
        super();
        loadCapacity = 0;
    }

    public Truck(double loadCapacity, int wheels, double weight) {
        super(wheels, weight);
        this.loadCapacity = loadCapacity;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    @Override
    public String toString() {
        return super.toString() +
               "Load capacity = " + loadCapacity + " tons\n";
    }
}

TestVehicles.java

package Inheritance.exercise1;

import Inheritance.exercise1.car.Car;
import Inheritance.exercise1.truck.Truck;

public class TestVehicles {
    public static void main(String[] args) {
        Car car = new Car(5, 4, 1500);
        Truck truck = new Truck(12.5, 6, 8000);

        System.out.println("Car Details:");
        System.out.println(car);

        System.out.println("Truck Details:");
        System.out.println(truck);
    }
}

How to Compile and Run
Compile all Java files (from project root):

bash
Copy
Edit
javac -d out src/Inheritance/exercise1/vehicle/Vehicle.java src/Inheritance/exercise1/car/Car.java src/Inheritance/exercise1/truck/Truck.java src/Inheritance/exercise1/TestVehicle.java
Run the program:

bash
Copy
Edit
java -cp out Inheritance.exercise1.TestVehicle
 Author
LungeloMK
GitHub: @LungeloMK

yaml
Copy
Edit

---

# Git commands to create and push repo

1. Initialize local repo and commit files:
```bash
git init
git add .
git commit -m "Initial commit: add Vehicle, Car, Truck, TestVehicle classes"
Create new GitHub repo named inheritance-exercise1-vehicles on GitHub website.

Link your local repo to GitHub and push:

bash
Copy
Edit
git remote add origin https://github.com/LungeloMK/inheritance-exercise1-vehicles.git
git branch -M main
git push -u origin main
