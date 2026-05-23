public class StringType {
    public static void main(String[] args) {
        // String literals (stored in String pool)
        String str1 = "Hello";
        String str2 = "Hello";

        // String object (stored in heap)
        String str3 = new String("Hello");

        System.out.println("=== String Type (Immutable) ===");
        System.out.println("str1 == str2 (same reference): " + (str1 == str2));
        System.out.println("str1 == str3 (different reference): " + (str1 == str3));
        System.out.println("str1.equals(str3) (same content): " + str1.equals(str3));

        // Immutability demonstration
        String original = "Java";
        String modified = original.concat(" Programming");
        System.out.println("\nImmutability:");
        System.out.println("Original: " + original);  // Still "Java"
        System.out.println("Modified: " + modified);  // "Java Programming"

        // String methods
        System.out.println("\nString operations:");
        System.out.println("Length: " + original.length());
        System.out.println("Uppercase: " + original.toUpperCase());
        System.out.println("Substring: " + modified.substring(0, 4));
    }
}
