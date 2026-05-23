import java.util.ArrayList;
import java.util.HashMap;

public class GenericTypes {
    // Generic class
    static class Box<T> {
        private T content;

        public void set(T content) {
            this.content = content;
        }

        public T get() {
            return content;
        }
    }

    // Generic method
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== Generic Types ===");

        // Generic class usage
        Box<Integer> intBox = new Box<>();
        intBox.set(42);
        System.out.println("Integer Box: " + intBox.get());

        Box<String> strBox = new Box<>();
        strBox.set("Hello Generics");
        System.out.println("String Box: " + strBox.get());

        // Generic collections
        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Java");
        stringList.add("Generics");
        System.out.println("\nArrayList<String>: " + stringList);

        HashMap<String, Integer> map = new HashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        System.out.println("HashMap<String, Integer>: " + map);

        // Generic method
        Integer[] intArray = {1, 2, 3, 4, 5};
        String[] strArray = {"A", "B", "C"};
        System.out.println("\nGeneric method with Integer[]: ");
        printArray(intArray);
        System.out.println("Generic method with String[]: ");
        printArray(strArray);
    }
}
