public class EnumTypes {
    // Simple enum
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    // Enum with fields and methods
    enum Planet {
        MERCURY(3.303e+23, 2.4397e6),
        EARTH(5.976e+24, 6.37814e6),
        MARS(6.421e+23, 3.3972e6);

        private final double mass;   // in kilograms
        private final double radius; // in meters

        Planet(double mass, double radius) {
            this.mass = mass;
            this.radius = radius;
        }

        public double getMass() { return mass; }
        public double getRadius() { return radius; }

        public double surfaceGravity() {
            final double G = 6.67300E-11;
            return G * mass / (radius * radius);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Enum Types ===");

        // Simple enum usage
        Day today = Day.FRIDAY;
        System.out.println("Today is: " + today);
        System.out.println("Ordinal value: " + today.ordinal());

        // Enum in switch statement
        switch (today) {
            case MONDAY:
                System.out.println("Start of work week");
                break;
            case FRIDAY:
                System.out.println("End of work week!");
                break;
            case SATURDAY:
            case SUNDAY:
                System.out.println("Weekend!");
                break;
            default:
                System.out.println("Midweek");
        }

        // Enum with fields and methods
        System.out.println("\nPlanet enum with fields:");
        for (Planet p : Planet.values()) {
            System.out.printf("%s: mass=%.3e kg, gravity=%.2f m/s²%n",
                p, p.getMass(), p.surfaceGravity());
        }
    }
}
