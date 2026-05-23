import java.io.*;
import java.util.Scanner;

// Custom resource class
class DatabaseConnection implements AutoCloseable {
    private String connectionId;

    public DatabaseConnection(String id) {
        this.connectionId = id;
        System.out.println("Opening database connection: " + connectionId);
    }

    public void executeQuery(String query) {
        System.out.println("Executing query: " + query);
    }

    @Override
    public void close() {
        System.out.println("Closing database connection: " + connectionId);
    }
}

// Another custom resource
class FileProcessor implements AutoCloseable {
    private String fileName;

    public FileProcessor(String fileName) {
        this.fileName = fileName;
        System.out.println("Opening file: " + fileName);
    }

    public void process() {
        System.out.println("Processing file: " + fileName);
    }

    @Override
    public void close() {
        System.out.println("Closing file: " + fileName);
    }
}

public class TryWithResources {
    public static void main(String[] args) {
        System.out.println("=== Try-with-Resources ===");

        // 1. Single resource
        System.out.println("--- Single Resource ---");
        try (DatabaseConnection conn = new DatabaseConnection("DB-001")) {
            conn.executeQuery("SELECT * FROM users");
        }  // Automatically closed
        System.out.println("Connection automatically closed\n");

        // 2. Multiple resources
        System.out.println("--- Multiple Resources ---");
        try (DatabaseConnection conn = new DatabaseConnection("DB-002");
             FileProcessor file = new FileProcessor("data.txt")) {
            conn.executeQuery("SELECT * FROM orders");
            file.process();
        }  // Both automatically closed in reverse order
        System.out.println("All resources automatically closed\n");

        // 3. With exception handling
        System.out.println("--- With Exception Handling ---");
        try (DatabaseConnection conn = new DatabaseConnection("DB-003")) {
            conn.executeQuery("SELECT * FROM products");
            throw new RuntimeException("Simulated error");
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        System.out.println("Resource closed despite exception\n");

        // 4. File operations
        System.out.println("--- File Operations ---");

        // Write to file
        try (FileWriter writer = new FileWriter("test.txt");
             BufferedWriter buffered = new BufferedWriter(writer)) {
            buffered.write("Hello, World!");
            buffered.newLine();
            buffered.write("Try-with-resources example");
            System.out.println("File written successfully");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        // Read from file
        try (FileReader reader = new FileReader("test.txt");
             BufferedReader buffered = new BufferedReader(reader)) {
            System.out.println("Reading file:");
            String line;
            while ((line = buffered.readLine()) != null) {
                System.out.println("  " + line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // 5. Suppressed exceptions
        System.out.println("\n--- Suppressed Exceptions ---");
        try (ProblematicResource resource = new ProblematicResource()) {
            resource.doWork();
        } catch (Exception e) {
            System.out.println("Main exception: " + e.getMessage());
            Throwable[] suppressed = e.getSuppressed();
            if (suppressed.length > 0) {
                System.out.println("Suppressed exceptions:");
                for (Throwable t : suppressed) {
                    System.out.println("  " + t.getMessage());
                }
            }
        }

        // 6. Effectively final variables (Java 9+)
        System.out.println("\n--- Effectively Final Variables ---");
        DatabaseConnection conn = new DatabaseConnection("DB-004");
        try (conn) {  // Can use effectively final variable
            conn.executeQuery("SELECT * FROM inventory");
        }

        System.out.println("\nTry-with-resources demonstration completed");
    }

    // Resource that throws exception in both work and close
    static class ProblematicResource implements AutoCloseable {
        public void doWork() throws Exception {
            System.out.println("Doing work...");
            throw new Exception("Error during work");
        }

        @Override
        public void close() throws Exception {
            System.out.println("Closing resource...");
            throw new Exception("Error during close");
        }
    }
}
