// Custom exception hierarchy
class DataAccessException extends Exception {
    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ServiceException extends Exception {
    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ApplicationException extends Exception {
    public ApplicationException(String message, Throwable cause) {
        super(message, cause);
    }
}

// Layered architecture simulation
class DataLayer {
    public void fetchData() throws DataAccessException {
        try {
            // Simulate database error
            throw new RuntimeException("Database connection timeout");
        } catch (RuntimeException e) {
            throw new DataAccessException("Failed to fetch data from database", e);
        }
    }
}

class ServiceLayer {
    private DataLayer dataLayer = new DataLayer();

    public void processRequest() throws ServiceException {
        try {
            dataLayer.fetchData();
        } catch (DataAccessException e) {
            throw new ServiceException("Service failed to process request", e);
        }
    }
}

class ApplicationLayer {
    private ServiceLayer serviceLayer = new ServiceLayer();

    public void handleRequest() throws ApplicationException {
        try {
            serviceLayer.processRequest();
        } catch (ServiceException e) {
            throw new ApplicationException("Application error occurred", e);
        }
    }
}

public class ExceptionChaining {
    public static void main(String[] args) {
        System.out.println("=== Exception Chaining and Stack Traces ===");

        // 1. Basic exception chaining
        System.out.println("--- Basic Exception Chaining ---");
        try {
            method1();
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Caused by: " + e.getCause().getMessage());
        }

        // 2. Multi-layer exception chaining
        System.out.println("\n--- Multi-Layer Exception Chain ---");
        ApplicationLayer app = new ApplicationLayer();
        try {
            app.handleRequest();
        } catch (ApplicationException e) {
            System.out.println("Top-level exception: " + e.getMessage());

            Throwable cause = e.getCause();
            int level = 1;
            while (cause != null) {
                System.out.println("  Level " + level + " cause: " + cause.getMessage());
                cause = cause.getCause();
                level++;
            }
        }

        // 3. Stack trace analysis
        System.out.println("\n--- Stack Trace Analysis ---");
        try {
            deepMethod1();
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("\nStack trace elements:");
            StackTraceElement[] stackTrace = e.getStackTrace();
            for (int i = 0; i < Math.min(5, stackTrace.length); i++) {
                StackTraceElement element = stackTrace[i];
                System.out.println("  " + element.getClassName() + "." + 
                                 element.getMethodName() + 
                                 " (Line " + element.getLineNumber() + ")");
            }
        }

        // 4. initCause() method
        System.out.println("\n--- Using initCause() ---");
        try {
            Exception original = new Exception("Original exception");
            Exception wrapper = new Exception("Wrapper exception");
            wrapper.initCause(original);
            throw wrapper;
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Cause: " + e.getCause().getMessage());
        }

        // 5. Rethrowing with additional context
        System.out.println("\n--- Rethrowing with Context ---");
        try {
            processWithContext("user123");
        } catch (Exception e) {
            System.out.println("Final exception: " + e.getMessage());
            System.out.println("Root cause: " + getRootCause(e).getMessage());
        }

        // 6. Printing full stack trace
        System.out.println("\n--- Full Stack Trace ---");
        try {
            causeChainedExceptions();
        } catch (Exception e) {
            System.out.println("Printing full stack trace:");
            e.printStackTrace();
        }

        System.out.println("\nException chaining demonstration completed");
    }

    static void method1() throws Exception {
        try {
            method2();
        } catch (Exception e) {
            throw new Exception("Error in method1", e);
        }
    }

    static void method2() throws Exception {
        throw new Exception("Original error in method2");
    }

    static void deepMethod1() {
        deepMethod2();
    }

    static void deepMethod2() {
        deepMethod3();
    }

    static void deepMethod3() {
        throw new RuntimeException("Error in deepMethod3");
    }

    static void processWithContext(String userId) throws Exception {
        try {
            // Simulate error
            throw new RuntimeException("Database error");
        } catch (RuntimeException e) {
            throw new Exception("Failed to process user: " + userId, e);
        }
    }

    static void causeChainedExceptions() throws Exception {
        try {
            try {
                throw new RuntimeException("Level 3: Database error");
            } catch (RuntimeException e) {
                throw new Exception("Level 2: Data access error", e);
            }
        } catch (Exception e) {
            throw new Exception("Level 1: Service error", e);
        }
    }

    static Throwable getRootCause(Throwable throwable) {
        Throwable cause = throwable;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        return cause;
    }
}
