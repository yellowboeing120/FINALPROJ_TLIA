public class AbstractClassExample {
    // Abstract base class
    static abstract class Employee {
        protected String name;
        protected int id;
        protected double baseSalary;

        public Employee(String name, int id, double baseSalary) {
            this.name = name;
            this.id = id;
            this.baseSalary = baseSalary;
        }

        // Abstract methods (must be implemented by subclasses)
        public abstract double calculateSalary();
        public abstract String getJobTitle();

        // Concrete methods (inherited by all subclasses)
        public void displayInfo() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Job Title: " + getJobTitle());
            System.out.println("Salary: $" + String.format("%.2f", calculateSalary()));
        }

        public String getName() {
            return name;
        }

        // Template method pattern
        public final void processPayroll() {
            System.out.println("Processing payroll for " + name);
            double salary = calculateSalary();
            System.out.println("Salary calculated: $" + String.format("%.2f", salary));
            deductTaxes(salary);
            System.out.println("Payroll processed successfully");
        }

        private void deductTaxes(double salary) {
            double tax = salary * 0.2;
            System.out.println("Tax deducted: $" + String.format("%.2f", tax));
        }
    }

    // Concrete subclass 1
    static class FullTimeEmployee extends Employee {
        private double bonus;

        public FullTimeEmployee(String name, int id, double baseSalary, double bonus) {
            super(name, id, baseSalary);
            this.bonus = bonus;
        }

        @Override
        public double calculateSalary() {
            return baseSalary + bonus;
        }

        @Override
        public String getJobTitle() {
            return "Full-Time Employee";
        }
    }

    // Concrete subclass 2
    static class PartTimeEmployee extends Employee {
        private int hoursWorked;
        private double hourlyRate;

        public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
            super(name, id, 0);  // No base salary
            this.hoursWorked = hoursWorked;
            this.hourlyRate = hourlyRate;
        }

        @Override
        public double calculateSalary() {
            return hoursWorked * hourlyRate;
        }

        @Override
        public String getJobTitle() {
            return "Part-Time Employee";
        }
    }

    // Concrete subclass 3
    static class Contractor extends Employee {
        private int projectsCompleted;
        private double ratePerProject;

        public Contractor(String name, int id, int projectsCompleted, double ratePerProject) {
            super(name, id, 0);
            this.projectsCompleted = projectsCompleted;
            this.ratePerProject = ratePerProject;
        }

        @Override
        public double calculateSalary() {
            return projectsCompleted * ratePerProject;
        }

        @Override
        public String getJobTitle() {
            return "Contractor";
        }
    }

    // Another abstract class hierarchy
    static abstract class Vehicle {
        protected String brand;
        protected int year;

        public Vehicle(String brand, int year) {
            this.brand = brand;
            this.year = year;
        }

        public abstract void start();
        public abstract void stop();
        public abstract int getMaxSpeed();

        public void displaySpecs() {
            System.out.println(brand + " (" + year + ") - Max Speed: " + getMaxSpeed() + " km/h");
        }
    }

    static class Car extends Vehicle {
        public Car(String brand, int year) {
            super(brand, year);
        }

        @Override
        public void start() {
            System.out.println("Car engine starting...");
        }

        @Override
        public void stop() {
            System.out.println("Car engine stopping...");
        }

        @Override
        public int getMaxSpeed() {
            return 200;
        }
    }

    static class Motorcycle extends Vehicle {
        public Motorcycle(String brand, int year) {
            super(brand, year);
        }

        @Override
        public void start() {
            System.out.println("Motorcycle engine revving...");
        }

        @Override
        public void stop() {
            System.out.println("Motorcycle engine stopping...");
        }

        @Override
        public int getMaxSpeed() {
            return 180;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Abstract Classes ===");

        // Cannot instantiate abstract class
        // Employee emp = new Employee("John", 1, 50000);  // Compilation error

        // Create concrete instances
        Employee fullTime = new FullTimeEmployee("Alice", 101, 60000, 5000);
        Employee partTime = new PartTimeEmployee("Bob", 102, 80, 25);
        Employee contractor = new Contractor("Charlie", 103, 5, 3000);

        // Display employee information
        System.out.println("--- Full-Time Employee ---");
        fullTime.displayInfo();

        System.out.println("\n--- Part-Time Employee ---");
        partTime.displayInfo();

        System.out.println("\n--- Contractor ---");
        contractor.displayInfo();

        // Process payroll (template method)
        System.out.println("\n--- Payroll Processing ---");
        fullTime.processPayroll();
        System.out.println();
        partTime.processPayroll();

        // Polymorphic array
        System.out.println("\n--- All Employees ---");
        Employee[] employees = {fullTime, partTime, contractor};
        double totalPayroll = 0;
        for (Employee emp : employees) {
            System.out.println(emp.getName() + " (" + emp.getJobTitle() + "): $" + 
                             String.format("%.2f", emp.calculateSalary()));
            totalPayroll += emp.calculateSalary();
        }
        System.out.println("Total Payroll: $" + String.format("%.2f", totalPayroll));

        // Vehicle hierarchy
        System.out.println("\n--- Vehicle Hierarchy ---");
        Vehicle car = new Car("Toyota", 2023);
        Vehicle motorcycle = new Motorcycle("Harley", 2022);

        car.start();
        car.displaySpecs();
        car.stop();

        System.out.println();

        motorcycle.start();
        motorcycle.displaySpecs();
        motorcycle.stop();
    }
}
