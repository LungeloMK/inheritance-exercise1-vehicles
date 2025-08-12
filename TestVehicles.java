
package testvehicles;

import Inheritance.exercise1.car.Car;
import Inheritance.exercise1.truck.Truck;
import Inheritance.exercise1.vehicle.Vehicle;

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
