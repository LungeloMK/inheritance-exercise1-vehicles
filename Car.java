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
