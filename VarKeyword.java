import java.util.ArrayList;
import java.util.HashMap;

public class VarKeyword {
    public static void main(String[] args) {
        System.out.println("=== var Keyword (Type Inference) ===");

        // Type inference with var
        var number = 42;                    // Inferred as int
        var message = "Hello, Java!";       // Inferred as String
        var pi = 3.14159;                   // Inferred as double
        var isActive = true;                // Inferred as boolean

        System.out.println("Primitive types with var:");
        System.out.println("number (int): " + number);
        System.out.println("message (String): " + message);
        System.out.println("pi (double): " + pi);
        System.out.println("isActive (boolean): " + isActive);

        // var with collections (reduces verbosity)
        var list = new ArrayList<String>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        var map = new HashMap<String, Integer>();
        map.put("One", 1);
        map.put("Two", 2);

        System.out.println("\nCollections with var:");
        System.out.println("ArrayList: " + list);
        System.out.println("HashMap: " + map);

        // var in loops
        System.out.println("\nvar in for-each loop:");
        for (var lang : list) {
            System.out.println("  - " + lang);
        }

        // var with complex types
        var array = new int[]{1, 2, 3, 4, 5};
        System.out.println("\nvar with array:");
        System.out.print("Array elements: ");
        for (var element : array) {
            System.out.print(element + " ");
        }
        System.out.println();

        // Note: var is still statically typed
        // number = "text";  // This would cause a compile error
        System.out.println("\nNote: var maintains static typing at compile time!");
    }
}
