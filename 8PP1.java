// File: VehicleDemo.java

abstract class Vehicle {
    // Abstract method
    public abstract void start();

    // Concrete method
    public void fuelType() {
        System.out.println("Uses fuel");
    }
}

// Car subclass
class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("Car starts with key");
    }
}

// Bike subclass
class Bike extends Vehicle {
    @Override
    public void start() {
        System.out.println("Bike starts with kick");
    }
}

// Test class with main method
public class VehicleDemo {
    public static void main(String[] args) {
        // Vehicle reference pointing to Car
        Vehicle myCar = new Car();
        myCar.start();      // Output: Car starts with key
        myCar.fuelType();   // Output: Uses fuel

        // Vehicle reference pointing to Bike
        Vehicle myBike = new Bike();
        myBike.start();     // Output: Bike starts with kick
        myBike.fuelType();  // Output: Uses fuel
    }
}
