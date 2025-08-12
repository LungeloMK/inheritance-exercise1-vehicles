package Inheritance.exercise1.vehicle;

public class Vehicle {
    private int wheels;
    private double weight;

    public Vehicle() {
        // default constructor
    }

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
