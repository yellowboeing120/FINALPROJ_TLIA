public class CompositionExample {
    // Components (building blocks)
    interface Engine {
        void start();
        void stop();
        String getType();
    }

    static class ElectricEngine implements Engine {
        @Override
        public void start() {
            System.out.println("Electric engine starting silently...");
        }

        @Override
        public void stop() {
            System.out.println("Electric engine stopping...");
        }

        @Override
        public String getType() {
            return "Electric";
        }
    }

    static class GasEngine implements Engine {
        @Override
        public void start() {
            System.out.println("Gas engine roaring to life...");
        }

        @Override
        public void stop() {
            System.out.println("Gas engine shutting down...");
        }

        @Override
        public String getType() {
            return "Gasoline";
        }
    }

    static class HybridEngine implements Engine {
        @Override
        public void start() {
            System.out.println("Hybrid engine starting efficiently...");
        }

        @Override
        public void stop() {
            System.out.println("Hybrid engine stopping...");
        }

        @Override
        public String getType() {
            return "Hybrid";
        }
    }

    // Transmission component
    interface Transmission {
        void shiftGear(int gear);
        String getType();
    }

    static class AutomaticTransmission implements Transmission {
        @Override
        public void shiftGear(int gear) {
            System.out.println("Automatically shifting to gear " + gear);
        }

        @Override
        public String getType() {
            return "Automatic";
        }
    }

    static class ManualTransmission implements Transmission {
        @Override
        public void shiftGear(int gear) {
            System.out.println("Manually shifting to gear " + gear);
        }

        @Override
        public String getType() {
            return "Manual";
        }
    }

    // Car using composition (HAS-A relationship)
    static class Car {
        private String model;
        private Engine engine;  // Composition
        private Transmission transmission;  // Composition

        public Car(String model, Engine engine, Transmission transmission) {
            this.model = model;
            this.engine = engine;
            this.transmission = transmission;
        }

        // Can change engine at runtime
        public void setEngine(Engine engine) {
            System.out.println("Replacing engine...");
            this.engine = engine;
        }

        public void start() {
            System.out.println(model + " starting...");
            engine.start();
        }

        public void stop() {
            System.out.println(model + " stopping...");
            engine.stop();
        }

        public void drive() {
            System.out.println(model + " is driving");
            transmission.shiftGear(3);
        }

        public void displaySpecs() {
            System.out.println("Model: " + model);
            System.out.println("Engine: " + engine.getType());
            System.out.println("Transmission: " + transmission.getType());
        }
    }

    // Another composition example: Computer
    static class CPU {
        private String model;
        private int cores;

        public CPU(String model, int cores) {
            this.model = model;
            this.cores = cores;
        }

        public void process() {
            System.out.println(model + " processing with " + cores + " cores");
        }

        public String getModel() {
            return model;
        }
    }

    static class RAM {
        private int sizeGB;

        public RAM(int sizeGB) {
            this.sizeGB = sizeGB;
        }

        public void load() {
            System.out.println("Loading data into " + sizeGB + "GB RAM");
        }

        public int getSize() {
            return sizeGB;
        }
    }

    static class Storage {
        private String type;
        private int capacityGB;

        public Storage(String type, int capacityGB) {
            this.type = type;
            this.capacityGB = capacityGB;
        }

        public void read() {
            System.out.println("Reading from " + capacityGB + "GB " + type);
        }

        public String getType() {
            return type;
        }
    }

    static class Computer {
        private CPU cpu;
        private RAM ram;
        private Storage storage;

        public Computer(CPU cpu, RAM ram, Storage storage) {
            this.cpu = cpu;
            this.ram = ram;
            this.storage = storage;
        }

        public void boot() {
            System.out.println("Computer booting...");
            storage.read();
            ram.load();
            cpu.process();
            System.out.println("Computer ready!");
        }

        // Can upgrade components
        public void upgradeRAM(RAM newRAM) {
            System.out.println("Upgrading RAM from " + ram.getSize() + "GB to " + newRAM.getSize() + "GB");
            this.ram = newRAM;
        }

        public void displaySpecs() {
            System.out.println("CPU: " + cpu.getModel());
            System.out.println("RAM: " + ram.getSize() + "GB");
            System.out.println("Storage: " + storage.getType());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Composition vs Inheritance ===");

        // Create cars with different components
        System.out.println("--- Electric Car ---");
        Car tesla = new Car("Tesla Model 3", 
                           new ElectricEngine(), 
                           new AutomaticTransmission());
        tesla.displaySpecs();
        tesla.start();
        tesla.drive();
        tesla.stop();

        System.out.println("\n--- Gas Car ---");
        Car mustang = new Car("Ford Mustang", 
                             new GasEngine(), 
                             new ManualTransmission());
        mustang.displaySpecs();
        mustang.start();
        mustang.drive();
        mustang.stop();

        System.out.println("\n--- Hybrid Car ---");
        Car prius = new Car("Toyota Prius", 
                           new HybridEngine(), 
                           new AutomaticTransmission());
        prius.displaySpecs();
        prius.start();
        prius.drive();
        prius.stop();

        // Runtime engine replacement (flexibility of composition)
        System.out.println("\n--- Engine Replacement ---");
        prius.setEngine(new ElectricEngine());
        prius.start();

        // Computer composition
        System.out.println("\n--- Computer Composition ---");
        Computer pc = new Computer(
            new CPU("Intel i7", 8),
            new RAM(16),
            new Storage("SSD", 512)
        );

        pc.displaySpecs();
        System.out.println();
        pc.boot();

        System.out.println();
        pc.upgradeRAM(new RAM(32));

        System.out.println("\n--- Benefits of Composition ---");
        System.out.println("1. Runtime flexibility (can swap components)");
        System.out.println("2. Loose coupling");
        System.out.println("3. Better testability");
        System.out.println("4. Avoids inheritance hierarchy problems");
        System.out.println("5. Favor composition over inheritance!");
    }
}
