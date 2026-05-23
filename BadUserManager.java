import java.util.ArrayList;

// BAD: God class with poor encapsulation
public class BadUserManager {
    // BAD: Public fields expose internal state
    public ArrayList users;  // BAD: Raw type, no generics
    public int totalUsers;
    public String lastError;

    public BadUserManager() {
        users = new ArrayList();
        totalUsers = 0;
    }

    // BAD: Does too many things - validation, storage, logging
    public void addUser(String name, String email, int age) {
        // Validation mixed with business logic
        if (name == null || name.isEmpty()) {
            lastError = "Name is required";
            System.out.println("ERROR: " + lastError);
            return;
        }

        if (!email.contains("@")) {
            lastError = "Invalid email";
            System.out.println("ERROR: " + lastError);
            return;
        }

        if (age < 0 || age > 150) {
            lastError = "Invalid age";
            System.out.println("ERROR: " + lastError);
            return;
        }

        // BAD: Creating string representation instead of object
        String user = name + "," + email + "," + age;
        users.add(user);
        totalUsers++;
        System.out.println("User added: " + user);
    }

    // BAD: String parsing logic mixed in
    public void printUsers() {
        System.out.println("Total users: " + totalUsers);
        for (Object obj : users) {
            String user = (String) obj;  // BAD: Unsafe casting
            String[] parts = user.split(",");
            System.out.println("Name: " + parts[0] + ", Email: " + parts[1] + ", Age: " + parts[2]);
        }
    }

    public static void main(String[] args) {
        BadUserManager manager = new BadUserManager();
        manager.addUser("Alice", "alice@email.com", 25);
        manager.addUser("", "bob@email.com", 30);  // Invalid
        manager.addUser("Charlie", "charlie@email.com", 35);
        manager.printUsers();
    }
}
