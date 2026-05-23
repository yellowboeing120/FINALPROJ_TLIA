public class InterfaceExample {
    // Interface defining flying behavior
    interface Flyable {
        void fly();
        void land();

        // Default method (Java 8+)
        default void takeOff() {
            System.out.println("Taking off...");
        }
    }

    // Interface defining swimming behavior
    interface Swimmable {
        void swim();

        default void dive() {
            System.out.println("Diving underwater...");
        }
    }

    // Interface for making sounds
    interface Soundable {
        void makeSound();

        // Static method in interface
        static void printInfo() {
            System.out.println("All animals can make sounds");
        }
    }

    // Base class
    static abstract class Animal {
        protected String name;

        public Animal(String name) {
            this.name = name;
        }

        public void eat() {
            System.out.println(name + " is eating");
        }
    }

    // Class implementing single interface
    static class Airplane implements Flyable {
        private String model;

        public Airplane(String model) {
            this.model = model;
        }

        @Override
        public void fly() {
            System.out.println(model + " is flying at 30,000 feet");
        }

        @Override
        public void land() {
            System.out.println(model + " is landing");
        }
    }

    // Class implementing multiple interfaces
    static class Duck extends Animal implements Flyable, Swimmable, Soundable {
        public Duck(String name) {
            super(name);
        }

        @Override
        public void fly() {
            System.out.println(name + " is flying low over the water");
        }

        @Override
        public void land() {
            System.out.println(name + " is landing on the pond");
        }

        @Override
        public void swim() {
            System.out.println(name + " is swimming in the pond");
        }

        @Override
        public void makeSound() {
            System.out.println(name + " says: Quack! Quack!");
        }
    }

    static class Fish extends Animal implements Swimmable, Soundable {
        public Fish(String name) {
            super(name);
        }

        @Override
        public void swim() {
            System.out.println(name + " is swimming in the ocean");
        }

        @Override
        public void makeSound() {
            System.out.println(name + " makes bubbles");
        }
    }

    static class Eagle extends Animal implements Flyable, Soundable {
        public Eagle(String name) {
            super(name);
        }

        @Override
        public void fly() {
            System.out.println(name + " soars high in the sky");
        }

        @Override
        public void land() {
            System.out.println(name + " lands on a tree branch");
        }

        @Override
        public void makeSound() {
            System.out.println(name + " screeches: Screech!");
        }
    }

    // Functional interface (single abstract method)
    @FunctionalInterface
    interface Comparable<T> {
        int compareTo(T other);
    }

    public static void main(String[] args) {
        System.out.println("=== Interfaces and Multiple Inheritance ===");

        // Create objects
        Duck duck = new Duck("Donald");
        Fish fish = new Fish("Nemo");
        Eagle eagle = new Eagle("Eddie");
        Airplane plane = new Airplane("Boeing 747");

        // Duck can do everything
        System.out.println("--- Duck (Multiple Interfaces) ---");
        duck.eat();
        duck.fly();
        duck.swim();
        duck.makeSound();
        duck.takeOff();  // Default method
        duck.dive();     // Default method

        // Fish can swim and make sound
        System.out.println("\n--- Fish ---");
        fish.eat();
        fish.swim();
        fish.makeSound();
        fish.dive();

        // Eagle can fly and make sound
        System.out.println("\n--- Eagle ---");
        eagle.eat();
        eagle.fly();
        eagle.land();
        eagle.makeSound();
        eagle.takeOff();

        // Airplane can only fly
        System.out.println("\n--- Airplane ---");
        plane.fly();
        plane.land();
        plane.takeOff();

        // Polymorphism with interfaces
        System.out.println("\n--- Interface Polymorphism ---");
        Flyable[] flyingThings = {duck, eagle, plane};
        System.out.println("All flying things:");
        for (Flyable thing : flyingThings) {
            thing.fly();
        }

        Swimmable[] swimmingThings = {duck, fish};
        System.out.println("\nAll swimming things:");
        for (Swimmable thing : swimmingThings) {
            thing.swim();
        }

        // Static method in interface
        System.out.println();
        Soundable.printInfo();

        // Interface type checking
        System.out.println("\n--- Type Checking ---");
        System.out.println("Duck can fly: " + (duck instanceof Flyable));
        System.out.println("Duck can swim: " + (duck instanceof Swimmable));
        System.out.println("Fish can fly: " + (fish instanceof Flyable));
        System.out.println("Fish can swim: " + (fish instanceof Swimmable));
    }
}
