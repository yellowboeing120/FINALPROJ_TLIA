public class PolymorphismExample {
    // Base class
    static abstract class Shape {
        protected String color;

        public Shape(String color) {
            this.color = color;
        }

        // Abstract method (must be overridden)
        public abstract double getArea();
        public abstract double getPerimeter();

        // Concrete method
        public void displayColor() {
            System.out.println("Color: " + color);
        }
    }

    static class Circle extends Shape {
        private double radius;

        public Circle(String color, double radius) {
            super(color);
            this.radius = radius;
        }

        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }

        @Override
        public double getPerimeter() {
            return 2 * Math.PI * radius;
        }

        @Override
        public String toString() {
            return "Circle(radius=" + radius + ", color=" + color + ")";
        }
    }

    static class Rectangle extends Shape {
        private double width;
        private double height;

        public Rectangle(String color, double width, double height) {
            super(color);
            this.width = width;
            this.height = height;
        }

        @Override
        public double getArea() {
            return width * height;
        }

        @Override
        public double getPerimeter() {
            return 2 * (width + height);
        }

        @Override
        public String toString() {
            return "Rectangle(width=" + width + ", height=" + height + ", color=" + color + ")";
        }
    }

    static class Triangle extends Shape {
        private double side1, side2, side3;

        public Triangle(String color, double side1, double side2, double side3) {
            super(color);
            this.side1 = side1;
            this.side2 = side2;
            this.side3 = side3;
        }

        @Override
        public double getArea() {
            // Heron's formula
            double s = getPerimeter() / 2;
            return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        }

        @Override
        public double getPerimeter() {
            return side1 + side2 + side3;
        }

        @Override
        public String toString() {
            return "Triangle(sides=" + side1 + "," + side2 + "," + side3 + ", color=" + color + ")";
        }
    }

    // Method demonstrating polymorphism
    public static void printShapeInfo(Shape shape) {
        System.out.println(shape);  // Calls overridden toString()
        System.out.printf("Area: %.2f\n", shape.getArea());
        System.out.printf("Perimeter: %.2f\n", shape.getPerimeter());
        shape.displayColor();
        System.out.println();
    }

    // Calculate total area of different shapes
    public static double calculateTotalArea(Shape[] shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.getArea();  // Dynamic binding
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("=== Polymorphism and Dynamic Binding ===");

        // Create different shapes
        Shape circle = new Circle("Red", 5.0);
        Shape rectangle = new Rectangle("Blue", 4.0, 6.0);
        Shape triangle = new Triangle("Green", 3.0, 4.0, 5.0);

        // Polymorphic behavior - same method, different implementations
        System.out.println("--- Individual Shapes ---");
        printShapeInfo(circle);
        printShapeInfo(rectangle);
        printShapeInfo(triangle);

        // Array of shapes (polymorphic collection)
        System.out.println("--- Shape Array (Polymorphism) ---");
        Shape[] shapes = {
            new Circle("Yellow", 3.0),
            new Rectangle("Purple", 5.0, 3.0),
            new Triangle("Orange", 6.0, 8.0, 10.0),
            new Circle("Pink", 4.0)
        };

        System.out.println("Processing array of shapes:");
        for (Shape shape : shapes) {
            System.out.println(shape + " -> Area: " + String.format("%.2f", shape.getArea()));
        }

        // Calculate total area
        double totalArea = calculateTotalArea(shapes);
        System.out.printf("\nTotal area of all shapes: %.2f\n", totalArea);

        // Runtime type checking
        System.out.println("\n--- Runtime Type Checking ---");
        for (Shape shape : shapes) {
            if (shape instanceof Circle) {
                System.out.println(shape + " is a Circle");
            } else if (shape instanceof Rectangle) {
                System.out.println(shape + " is a Rectangle");
            } else if (shape instanceof Triangle) {
                System.out.println(shape + " is a Triangle");
            }
        }
    }
}
