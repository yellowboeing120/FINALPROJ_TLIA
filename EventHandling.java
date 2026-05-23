import java.util.*;

// Event class
class UserEvent {
    private String eventType;
    private String username;
    private long timestamp;

    public UserEvent(String eventType, String username) {
        this.eventType = eventType;
        this.username = username;
        this.timestamp = System.currentTimeMillis();
    }

    public String getEventType() { return eventType; }
    public String getUsername() { return username; }
    public long getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("UserEvent[type=%s, user=%s, time=%d]", 
                           eventType, username, timestamp);
    }
}

// Event listener interface
interface UserEventListener {
    void onUserEvent(UserEvent event);
}

// Event source (Observable)
class UserManager {
    private List<UserEventListener> listeners = new ArrayList<>();

    // Register listener
    public void addEventListener(UserEventListener listener) {
        listeners.add(listener);
        System.out.println("Listener registered: " + listener.getClass().getSimpleName());
    }

    // Unregister listener
    public void removeEventListener(UserEventListener listener) {
        listeners.remove(listener);
        System.out.println("Listener removed: " + listener.getClass().getSimpleName());
    }

    // Fire event to all listeners
    private void fireEvent(UserEvent event) {
        for (UserEventListener listener : listeners) {
            listener.onUserEvent(event);
        }
    }

    // Business methods that trigger events
    public void loginUser(String username) {
        System.out.println("\n[UserManager] User logging in: " + username);
        fireEvent(new UserEvent("LOGIN", username));
    }

    public void logoutUser(String username) {
        System.out.println("\n[UserManager] User logging out: " + username);
        fireEvent(new UserEvent("LOGOUT", username));
    }

    public void registerUser(String username) {
        System.out.println("\n[UserManager] User registering: " + username);
        fireEvent(new UserEvent("REGISTER", username));
    }
}

// Concrete listener implementations
class LoggingListener implements UserEventListener {
    @Override
    public void onUserEvent(UserEvent event) {
        System.out.println("  [Logger] " + event);
    }
}

class EmailNotificationListener implements UserEventListener {
    @Override
    public void onUserEvent(UserEvent event) {
        if (event.getEventType().equals("REGISTER")) {
            System.out.println("  [Email] Sending welcome email to " + event.getUsername());
        } else if (event.getEventType().equals("LOGIN")) {
            System.out.println("  [Email] Login notification sent to " + event.getUsername());
        }
    }
}

class SecurityListener implements UserEventListener {
    private Map<String, Integer> loginAttempts = new HashMap<>();

    @Override
    public void onUserEvent(UserEvent event) {
        if (event.getEventType().equals("LOGIN")) {
            String user = event.getUsername();
            loginAttempts.put(user, loginAttempts.getOrDefault(user, 0) + 1);
            System.out.println("  [Security] Login count for " + user + ": " + 
                             loginAttempts.get(user));
        }
    }
}

// Custom event system with typed events
class OrderEvent {
    enum Type { CREATED, SHIPPED, DELIVERED, CANCELLED }

    private Type type;
    private String orderId;
    private double amount;

    public OrderEvent(Type type, String orderId, double amount) {
        this.type = type;
        this.orderId = orderId;
        this.amount = amount;
    }

    public Type getType() { return type; }
    public String getOrderId() { return orderId; }
    public double getAmount() { return amount; }
}

interface OrderEventListener {
    void onOrderCreated(OrderEvent event);
    void onOrderShipped(OrderEvent event);
    void onOrderDelivered(OrderEvent event);
    void onOrderCancelled(OrderEvent event);
}

// Adapter pattern for selective event handling
abstract class OrderEventAdapter implements OrderEventListener {
    public void onOrderCreated(OrderEvent event) {}
    public void onOrderShipped(OrderEvent event) {}
    public void onOrderDelivered(OrderEvent event) {}
    public void onOrderCancelled(OrderEvent event) {}
}

class OrderManager {
    private List<OrderEventListener> listeners = new ArrayList<>();

    public void addEventListener(OrderEventListener listener) {
        listeners.add(listener);
    }

    public void createOrder(String orderId, double amount) {
        System.out.println("\n[OrderManager] Creating order: " + orderId);
        OrderEvent event = new OrderEvent(OrderEvent.Type.CREATED, orderId, amount);
        for (OrderEventListener listener : listeners) {
            listener.onOrderCreated(event);
        }
    }

    public void shipOrder(String orderId, double amount) {
        System.out.println("\n[OrderManager] Shipping order: " + orderId);
        OrderEvent event = new OrderEvent(OrderEvent.Type.SHIPPED, orderId, amount);
        for (OrderEventListener listener : listeners) {
            listener.onOrderShipped(event);
        }
    }
}

public class EventHandling {
    public static void main(String[] args) {
        System.out.println("=== Event Handling (Observer Pattern) ===");

        // 1. Basic event system
        System.out.println("--- Basic Event System ---");
        UserManager userManager = new UserManager();

        // Register listeners
        userManager.addEventListener(new LoggingListener());
        userManager.addEventListener(new EmailNotificationListener());
        userManager.addEventListener(new SecurityListener());

        // Trigger events
        userManager.registerUser("alice");
        userManager.loginUser("alice");
        userManager.loginUser("alice");
        userManager.logoutUser("alice");

        // 2. Lambda listeners
        System.out.println("\n--- Lambda Event Listeners ---");
        UserManager userManager2 = new UserManager();

        // Add listener using lambda
        userManager2.addEventListener(event -> {
            System.out.println("  [Lambda] Event received: " + event.getEventType());
        });

        userManager2.loginUser("bob");

        // 3. Anonymous inner class listener
        System.out.println("\n--- Anonymous Inner Class Listener ---");
        userManager2.addEventListener(new UserEventListener() {
            @Override
            public void onUserEvent(UserEvent event) {
                System.out.println("  [Anonymous] Processing: " + event.getUsername());
            }
        });

        userManager2.registerUser("charlie");

        // 4. Typed event system
        System.out.println("\n--- Typed Event System ---");
        OrderManager orderManager = new OrderManager();

        // Listener that handles only specific events
        orderManager.addEventListener(new OrderEventAdapter() {
            @Override
            public void onOrderCreated(OrderEvent event) {
                System.out.println("  [Inventory] Reserve items for order: " + 
                                 event.getOrderId());
            }

            @Override
            public void onOrderShipped(OrderEvent event) {
                System.out.println("  [Inventory] Update stock for order: " + 
                                 event.getOrderId());
            }
        });

        orderManager.addEventListener(new OrderEventAdapter() {
            @Override
            public void onOrderCreated(OrderEvent event) {
                System.out.println("  [Payment] Process payment: $" + event.getAmount());
            }
        });

        orderManager.createOrder("ORD-001", 99.99);
        orderManager.shipOrder("ORD-001", 99.99);

        // 5. Event filtering
        System.out.println("\n--- Event Filtering ---");
        UserManager userManager3 = new UserManager();

        userManager3.addEventListener(event -> {
            if (event.getEventType().equals("LOGIN")) {
                System.out.println("  [Filter] Login event: " + event.getUsername());
            }
        });

        userManager3.loginUser("david");
        userManager3.registerUser("david");  // Won't be logged
        userManager3.logoutUser("david");    // Won't be logged

        System.out.println("\n=== Event Handling Summary ===");
        System.out.println("1. Observer pattern decouples event sources from handlers");
        System.out.println("2. Multiple listeners can respond to same event");
        System.out.println("3. Listeners can be added/removed dynamically");
        System.out.println("4. Lambda expressions simplify listener creation");
        System.out.println("5. Adapter pattern allows selective event handling");

        System.out.println("\nEvent handling demonstration completed");
    }
}
