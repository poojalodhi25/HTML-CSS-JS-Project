// Parent Class
class Animal1 {
    void eat() {
        System.out.println("Animal eats food.");
    }

    void sleep() {
        System.out.println("Animal sleeps.");
    }
}

// Child Class
class Dog extends Animal1 {
    void bark() {
        System.out.println("Dog barks loudly.");
    }
}

// Main Class
public class InheritanceAnimal {
    public static void main(String[] args) {
        Dog myDog = new Dog();  // Object of Dog

        // Using inherited methods
        myDog.eat();    // from Animal1
        myDog.sleep();  // from Animal1

        // Using Dog's own method
        myDog.bark();   // from Dog
    }
}
