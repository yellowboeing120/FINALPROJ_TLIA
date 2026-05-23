public class InheritanceExample {
    // Base class (superclass/parent)
    static class Animal {
        protected String name;
        protected int age;

        public Animal(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public void eat() {
            System.out.println(name + " is eating");
        }

        public void sleep() {
            System.out.println(name + " is sleeping");
        }

        public void makeSound() {
            System.out.println(name + " makes a sound");
        }

        public void displayInfo() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    // Derived class (subclass/child)
    static class Dog extends Animal {
        private String breed;

        public Dog(String name, int age, String breed) {
            super(name, age);  // Call parent constructor
            this.breed = breed;
        }

        // Method overriding
        @Override
        public void makeSound() {
            System.out.println(name + " barks: Woof! Woof!");
        }

        // Additional method specific to Dog
        public void fetch() {
            System.out.println(name + " is fetching the ball");
        }

        @Override
        public void displayInfo() {
            super.displayInfo();  // Call parent method
            System.out.println("Breed: " + breed);
        }
    }

    static class Cat extends Animal {
        private boolean isIndoor;

        public Cat(String name, int age, boolean isIndoor) {
            super(name, age);
            this.isIndoor = isIndoor;
        }

        @Override
        public void makeSound() {
            System.out.println(name + " meows: Meow!");
        }

        public void scratch() {
            System.out.println(name + " is scratching");
        }

        @Override
        public void displayInfo() {
            super.displayInfo();
            System.out.println("Indoor cat: " + isIndoor);
        }
    }

    static class Bird extends Animal {
        private double wingSpan;

        public Bird(String name, int age, double wingSpan) {
            super(name, age);
            this.wingSpan = wingSpan;
        }

        @Override
        public void makeSound() {
            System.out.println(name + " chirps: Tweet! Tweet!");
        }

        public void fly() {
            System.out.println(name + " is flying with wingspan " + wingSpan + "cm");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Inheritance and Method Overriding ===");

        // Create objects
        Animal genericAnimal = new Animal("Generic", 5);
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        Cat cat = new Cat("Whiskers", 2, true);
        Bird bird = new Bird("Tweety", 1, 15.5);

        // Inherited methods work for all
        System.out.println("--- Common Behaviors ---");
        genericAnimal.eat();
        dog.eat();
        cat.eat();
        bird.eat();

        // Overridden methods show polymorphic behavior
        System.out.println("\n--- Polymorphic Behavior ---");
        genericAnimal.makeSound();
        dog.makeSound();
        cat.makeSound();
        bird.makeSound();

        // Subclass-specific methods
        System.out.println("\n--- Subclass-Specific Methods ---");
        dog.fetch();
        cat.scratch();
        bird.fly();

        // Display info (overridden with super call)
        System.out.println("\n--- Display Info ---");
        dog.displayInfo();
        System.out.println();
        cat.displayInfo();
        System.out.println();
        bird.displayInfo();
    }
}
