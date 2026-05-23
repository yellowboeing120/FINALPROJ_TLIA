import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// GOOD: Immutable User class with proper encapsulation
class User {
    private final String name;
    private final String email;
    private final int age;

    public User(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return String.format("User{name='%s', email='%s', age=%d}", name, email, age);
    }
}

// GOOD: Custom exception for validation errors
class ValidationException extends Exception {
    public ValidationException(String message) {
        super(message);
    }
}

// GOOD: Separate validator class (Single Responsibility)
class UserValidator {
    public void validate(String name, String email, int age) throws ValidationException {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Name cannot be empty");
        }

        if (email == null || !email.contains("@")) {
            throw new ValidationException("Invalid email format");
        }

        if (age < 0 || age > 150) {
            throw new ValidationException("Age must be between 0 and 150");
        }
    }
}

// GOOD: Repository for data storage (Single Responsibility)
class UserRepository {
    private final List<User> users;

    public UserRepository() {
        this.users = new ArrayList<>();
    }

    public void add(User user) {
        users.add(user);
    }

    public List<User> getAll() {
        return Collections.unmodifiableList(users);  // Return immutable view
    }

    public int count() {
        return users.size();
    }
}

// GOOD: Manager coordinates between components
class UserService {
    private final UserValidator validator;
    private final UserRepository repository;

    public UserService() {
        this.validator = new UserValidator();
        this.repository = new UserRepository();
    }

    public void addUser(String name, String email, int age) throws ValidationException {
        validator.validate(name, email, age);
        User user = new User(name, email, age);
        repository.add(user);
        System.out.println("User added successfully: " + user.getName());
    }

    public void printAllUsers() {
        System.out.println("\nTotal users: " + repository.count());
        for (User user : repository.getAll()) {
            System.out.println("  " + user);
        }
    }
}

// Main class
public class GoodUserManager {
    public static void main(String[] args) {
        UserService service = new UserService();

        try {
            service.addUser("Alice", "alice@email.com", 25);
            service.addUser("", "bob@email.com", 30);  // Will throw exception
        } catch (ValidationException e) {
            System.err.println("Validation error: " + e.getMessage());
        }

        try {
            service.addUser("Charlie", "charlie@email.com", 35);
        } catch (ValidationException e) {
            System.err.println("Validation error: " + e.getMessage());
        }

        service.printAllUsers();
    }
}
