public class ArrayTypes {
    public static void main(String[] args) {
        // Array declaration and initialization
        int[] intArray = {1, 2, 3, 4, 5};
        String[] stringArray = new String[3];
        stringArray[0] = "Java";
        stringArray[1] = "Python";
        stringArray[2] = "C++";

        // Multi-dimensional arrays
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("=== Array Types ===");
        System.out.println("Int array length: " + intArray.length);
        System.out.print("Int array elements: ");
        for (int num : intArray) {
            System.out.print(num + " ");
        }

        System.out.println("\n\nString array:");
        for (int i = 0; i < stringArray.length; i++) {
            System.out.println("  [" + i + "]: " + stringArray[i]);
        }

        System.out.println("\n2D Array (Matrix):");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Array is a reference type
        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1;  // Both reference same array
        arr2[0] = 99;
        System.out.println("\nReference behavior: arr1[0] = " + arr1[0]);
    }
}
