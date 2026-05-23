import java.util.Date;
import java.util.Arrays;

public class ImmutableClass {
    // Immutable Person class
    static final class Person {
        private final String name;
        private final int age;
        private final Date birthDate;
        private final String[] hobbies;

        public Person(String name, int age, Date birthDate, String[] hobbies) {
            this.name = name;
            this.age = age;
            // Defensive copy of mutable object
            this.birthDate = new Date(birthDate.getTime());
            // Defensive copy of array
            this.hobbies = Arrays.copyOf(hobbies, hobbies.length);
        }

        // Only getters, no setters
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        // Return defensive copy
        public Date getBirthDate() {
            return new Date(birthDate.getTime());
        }

        // Return defensive copy
        public String[] getHobbies() {
            return Arrays.copyOf(hobbies, hobbies.length);
        }

        // Methods that "modify" return new instances
        public Person withName(String newName) {
            return new Person(newName, this.age, this.birthDate, this.hobbies);
        }

        public Person withAge(int newAge) {
            return new Person(this.name, newAge, this.birthDate, this.hobbies);
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + 
                   ", hobbies=" + Arrays.toString(hobbies) + "}";
        }
    }

    // Immutable Point class
    static final class Point {
        private final int x;
        private final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() { return x; }
        public int getY() { return y; }

        // Returns new instance instead of modifying
        public Point move(int dx, int dy) {
            return new Point(x + dx, y + dy);
        }

        public double distanceFrom(Point other) {
            int dx = this.x - other.x;
            int dy = this.y - other.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Immutable Classes ===");

        // Create immutable person
        String[] hobbies = {"Reading", "Gaming", "Coding"};
        Date birthDate = new Date(90, 0, 1);  // Jan 1, 1990
        Person person = new Person("Alice", 25, birthDate, hobbies);

        System.out.println("Original person: " + person);

        // Try to modify through external reference (won't affect person)
        hobbies[0] = "Swimming";
        System.out.println("After modifying external array: " + person);

        // Try to modify through getter (won't affect person)
        String[] retrievedHobbies = person.getHobbies();
        retrievedHobbies[0] = "Dancing";
        System.out.println("After modifying retrieved array: " + person);

        // "Modify" by creating new instance
        Person olderPerson = person.withAge(26);
        System.out.println("\nOriginal person: " + person);
        System.out.println("Older person: " + olderPerson);

        // Immutable Point
        System.out.println("\n--- Immutable Point ---");
        Point p1 = new Point(0, 0);
        System.out.println("p1: " + p1);

        Point p2 = p1.move(5, 3);
        System.out.println("p1 after move: " + p1);  // Unchanged
        System.out.println("p2 (new point): " + p2);

        System.out.println("Distance: " + p1.distanceFrom(p2));

        // Benefits of immutability
        System.out.println("\n--- Benefits ---");
        System.out.println("1. Thread-safe (no synchronization needed)");
        System.out.println("2. Can be safely shared");
        System.out.println("3. Can be cached");
        System.out.println("4. Good for hash keys");
    }
}
