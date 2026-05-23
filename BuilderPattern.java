public class BuilderPattern {
    // Complex class with many optional parameters
    static class Computer {
        // Required parameters
        private final String CPU;
        private final String RAM;

        // Optional parameters
        private final String storage;
        private final String GPU;
        private final String motherboard;
        private final String powerSupply;
        private final boolean hasWiFi;
        private final boolean hasBluetooth;

        // Private constructor (only builder can create)
        private Computer(Builder builder) {
            this.CPU = builder.CPU;
            this.RAM = builder.RAM;
            this.storage = builder.storage;
            this.GPU = builder.GPU;
            this.motherboard = builder.motherboard;
            this.powerSupply = builder.powerSupply;
            this.hasWiFi = builder.hasWiFi;
            this.hasBluetooth = builder.hasBluetooth;
        }

        // Static Builder class
        public static class Builder {
            // Required parameters
            private final String CPU;
            private final String RAM;

            // Optional parameters with default values
            private String storage = "256GB SSD";
            private String GPU = "Integrated";
            private String motherboard = "Standard";
            private String powerSupply = "500W";
            private boolean hasWiFi = false;
            private boolean hasBluetooth = false;

            // Constructor with required parameters
            public Builder(String CPU, String RAM) {
                this.CPU = CPU;
                this.RAM = RAM;
            }

            // Fluent methods for optional parameters
            public Builder storage(String storage) {
                this.storage = storage;
                return this;
            }

            public Builder GPU(String GPU) {
                this.GPU = GPU;
                return this;
            }

            public Builder motherboard(String motherboard) {
                this.motherboard = motherboard;
                return this;
            }

            public Builder powerSupply(String powerSupply) {
                this.powerSupply = powerSupply;
                return this;
            }

            public Builder hasWiFi(boolean hasWiFi) {
                this.hasWiFi = hasWiFi;
                return this;
            }

            public Builder hasBluetooth(boolean hasBluetooth) {
                this.hasBluetooth = hasBluetooth;
                return this;
            }

            // Build method creates the Computer
            public Computer build() {
                return new Computer(this);
            }
        }

        @Override
        public String toString() {
            return "Computer{" +
                   "\n  CPU='" + CPU + '\'' +
                   "\n  RAM='" + RAM + '\'' +
                   "\n  Storage='" + storage + '\'' +
                   "\n  GPU='" + GPU + '\'' +
                   "\n  Motherboard='" + motherboard + '\'' +
                   "\n  Power Supply='" + powerSupply + '\'' +
                   "\n  WiFi=" + hasWiFi +
                   "\n  Bluetooth=" + hasBluetooth +
                   "\n}";
        }
    }

    // Another example: Pizza builder
    static class Pizza {
        private final String size;
        private final boolean cheese;
        private final boolean pepperoni;
        private final boolean mushrooms;
        private final boolean olives;

        private Pizza(Builder builder) {
            this.size = builder.size;
            this.cheese = builder.cheese;
            this.pepperoni = builder.pepperoni;
            this.mushrooms = builder.mushrooms;
            this.olives = builder.olives;
        }

        public static class Builder {
            private final String size;
            private boolean cheese = false;
            private boolean pepperoni = false;
            private boolean mushrooms = false;
            private boolean olives = false;

            public Builder(String size) {
                this.size = size;
            }

            public Builder addCheese() {
                this.cheese = true;
                return this;
            }

            public Builder addPepperoni() {
                this.pepperoni = true;
                return this;
            }

            public Builder addMushrooms() {
                this.mushrooms = true;
                return this;
            }

            public Builder addOlives() {
                this.olives = true;
                return this;
            }

            public Pizza build() {
                return new Pizza(this);
            }
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder(size + " Pizza with: ");
            if (cheese) sb.append("Cheese ");
            if (pepperoni) sb.append("Pepperoni ");
            if (mushrooms) sb.append("Mushrooms ");
            if (olives) sb.append("Olives ");
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Builder Pattern ===");

        // Building a basic computer
        System.out.println("--- Basic Computer ---");
        Computer basicPC = new Computer.Builder("Intel i5", "8GB")
                .build();
        System.out.println(basicPC);

        // Building a gaming computer
        System.out.println("\n--- Gaming Computer ---");
        Computer gamingPC = new Computer.Builder("Intel i9", "32GB")
                .storage("1TB NVMe SSD")
                .GPU("NVIDIA RTX 4080")
                .motherboard("ASUS ROG")
                .powerSupply("850W")
                .hasWiFi(true)
                .hasBluetooth(true)
                .build();
        System.out.println(gamingPC);

        // Building pizzas
        System.out.println("\n--- Pizza Orders ---");
        Pizza margherita = new Pizza.Builder("Medium")
                .addCheese()
                .build();
        System.out.println(margherita);

        Pizza supreme = new Pizza.Builder("Large")
                .addCheese()
                .addPepperoni()
                .addMushrooms()
                .addOlives()
                .build();
        System.out.println(supreme);

        System.out.println("\n--- Builder Pattern Benefits ---");
        System.out.println("1. Readable and fluent API");
        System.out.println("2. Immutable objects");
        System.out.println("3. No telescoping constructors");
        System.out.println("4. Optional parameters handled elegantly");
    }
}
