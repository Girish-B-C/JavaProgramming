// Parent class
package JavaBasics;

class Vehicle {
    String brand = "Generic Vehicle";

    // final method — cannot be overridden
    public final void start() {
        System.out.println("Vehicle is starting...");
    }
}

// Child class
class Car extends Vehicle {
    String brand = "Car Brand";

    // static variable — shared among all objects
    static int totalCars = 0;

    // final variable — value cannot be changed after initialization
    final int wheels = 4;

    // Constructor
    public Car(String brand) {
        // 'this' refers to current object's variable
        this.brand = brand;
        
        // 'super' refers to parent class variable
        System.out.println("Parent brand: " + super.brand);
        System.out.println("Child brand: " + this.brand);

        totalCars++; // increment static variable
    }

    // static method — can be called without object creation
    public static void showTotalCars() {
        System.out.println("Total cars created: " + totalCars);
    }

    public void displayDetails() {
        System.out.println(brand + " has " + wheels + " wheels.");
    }
}

public class SpecialKeywords {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota");
        car1.displayDetails();
        
        Car car2 = new Car("Honda");
        car2.displayDetails();

        // Static method call
        Car.showTotalCars();

        // Demonstrating final method from parent
        car1.start();
    }
}
