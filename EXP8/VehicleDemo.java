// Superclass
class Vehicle {

    // Method to be overridden
    public void start() {
        System.out.println("Vehicle is starting");
    }

    // Method overloading (not overriding)
    public void start(String mode) {
        System.out.println("Vehicle is starting in " + mode + " mode");
    }
}

// Subclass 1
class Car extends Vehicle {

    // Overriding the start method
    public void start() {
        System.out.println("Car is starting");
    }
}

// Subclass 2
class Bike extends Vehicle {

    // Overriding the start method
    public void start() {
        System.out.println("Bike is starting");
    }
}

// Main class
public class VehicleDemo {

    public static void main(String[] args) {

        // Create instances
        Vehicle myVehicle = new Vehicle();
        Vehicle myCar = new Car();   // Vehicle reference to Car object
        Vehicle myBike = new Bike(); // Vehicle reference to Bike object

        // Call overridden methods
        myVehicle.start(); // Vehicle method
        myCar.start();     // Car method
        myBike.start();    // Bike method

        // Demonstrate method overloading
        myVehicle.start("eco");
    }
}