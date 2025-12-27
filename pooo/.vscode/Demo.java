// Parent class
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

// Child class
class Car extends Vehicle {
    void speed() {
        System.out.println("Car is running at high speed...");
    }
}

// Main class with main() method
public class Demo {
    public static void main(String[] args) {
        Car myCar = new Car();  // Object of child class

        myCar.speed();  // Child class method
        myCar.start();  // Inherited method from Vehicle
    }
}
