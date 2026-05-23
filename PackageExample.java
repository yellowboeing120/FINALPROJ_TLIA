// Simulating package structure in single file

public class PackageExample {
    // Public class - accessible everywhere
    public static class PublicClass {
        public void publicMethod() {
            System.out.println("Public method - accessible everywhere");
        }

        private void privateMethod() {
            System.out.println("Private method - only within this class");
        }

        protected void protectedMethod() {
            System.out.println("Protected method - subclasses and same package");
        }

        void packagePrivateMethod() {
            System.out.println("Package-private method - same package only");
        }
    }

    // Package-private class (default access)
    static class PackagePrivateClass {
        void doSomething() {
            System.out.println("Package-private class method");
        }
    }

    // Utility class with private constructor (cannot be instantiated)
    public static class MathUtils {
        // Private constructor prevents instantiation
        private MathUtils() {
            throw new AssertionError("Utility class - do not instantiate");
        }

        // Public static methods
        public static int add(int a, int b) {
            return a + b;
        }

        public static int multiply(int a, int b) {
            return a * b;
        }

        // Private helper method
        private static boolean isValid(int n) {
            return n >= 0;
        }
    }

    // Class with nested classes demonstrating encapsulation
    public static class OuterClass {
        private int outerField = 10;

        // Public inner class
        public class InnerClass {
            public void accessOuter() {
                System.out.println("Inner accessing outer field: " + outerField);
            }
        }

        // Private inner class (hidden implementation detail)
        private class PrivateInner {
            void doWork() {
                System.out.println("Private inner class working");
            }
        }

        // Static nested class
        public static class StaticNested {
            public void display() {
                System.out.println("Static nested class");
                // Cannot access outerField (not static context)
            }
        }

        public void usePrivateInner() {
            PrivateInner inner = new PrivateInner();
            inner.doWork();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Information Hiding with Packages ===");

        // Public class usage
        System.out.println("--- Access Modifiers ---");
        PublicClass obj = new PublicClass();
        obj.publicMethod();
        obj.protectedMethod();
        obj.packagePrivateMethod();
        // obj.privateMethod();  // Compilation error

        // Package-private class
        System.out.println("\n--- Package-Private Class ---");
        PackagePrivateClass pkgClass = new PackagePrivateClass();
        pkgClass.doSomething();

        // Utility class (static methods only)
        System.out.println("\n--- Utility Class ---");
        System.out.println("MathUtils.add(5, 3) = " + MathUtils.add(5, 3));
        System.out.println("MathUtils.multiply(4, 7) = " + MathUtils.multiply(4, 7));
        // MathUtils utils = new MathUtils();  // Compilation error

        // Nested classes
        System.out.println("\n--- Nested Classes ---");
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.accessOuter();

        outer.usePrivateInner();

        OuterClass.StaticNested nested = new OuterClass.StaticNested();
        nested.display();

        System.out.println("\n--- Benefits of Information Hiding ---");
        System.out.println("1. Reduces coupling between modules");
        System.out.println("2. Allows implementation changes without affecting clients");
        System.out.println("3. Prevents misuse of internal APIs");
        System.out.println("4. Supports modular design");
    }
}
