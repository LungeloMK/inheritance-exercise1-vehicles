package Inheritance.exercise1.truck;

import Inheritance.exercise1.vehicle.Vehicle;

public class Truck extends Vehicle {
    private double loadCapacity; // in tons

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
