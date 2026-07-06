package part1_arrays;

import java.util.Arrays;

/**
 * Part 1. Array Syntax
 * Shows: array creation, different element types, length,
 * element access, out-of-bounds error, and three iteration styles.
 */
public class Part1Arrays {

    public static void main(String[] args) {

        // ================================================
        // Part 1.1 -- Three ways to create an array
        // ================================================
        System.out.println("=== Part 1.1 -- Array Creation ===");

        // With predefined size
        int[] fixed = new int[10];
        System.out.println("Predefined size  new int[10]        => length: " + fixed.length);

        // With size from a variable
        int size = 5;
        double[] sized = new double[size];
        System.out.println("Size from var    new double[size=5] => length: " + sized.length);

        // Literal -- values written directly
        int[] numbers = {7, 3, 15, 42, 8, 1, 99, 23};
        System.out.println("Literal int[]                       => " + Arrays.toString(numbers));

        // ================================================
        // Part 1.2 -- Different element types
        // ================================================
        System.out.println("\n=== Part 1.2 -- Different Types ===");

        int[]     ints    = {10, 20, 30};
        double[]  doubles = {1.1, 2.2, 3.3};
        String[]  strings = {"Java", "Array", "Lab6"};
        char[]    chars   = {'A', 'B', 'C'};
        boolean[] bools   = {true, false, true};

        System.out.println("int[]     => " + Arrays.toString(ints));
        System.out.println("double[]  => " + Arrays.toString(doubles));
        System.out.println("String[]  => " + Arrays.toString(strings));
        System.out.println("char[]    => " + Arrays.toString(chars));
        System.out.println("boolean[] => " + Arrays.toString(bools));

        // ================================================
        // Part 1.3 -- array.length
        // ================================================
        System.out.println("\n=== Part 1.3 -- array.length ===");
        System.out.println("numbers.length = " + numbers.length);
        System.out.println("strings.length = " + strings.length);

        // ================================================
        // Part 1.4 -- Set and access elements by index
        // ================================================
        System.out.println("\n=== Part 1.4 -- Access by Index ===");

        int[] scores = new int[5];

        // Assign
        scores[0] = 88;
        scores[1] = 74;
        scores[2] = 91;
        scores[3] = 65;
        scores[4] = 45;

        // Read
        System.out.println("scores[0] = " + scores[0]);
        System.out.println("scores[2] = " + scores[2]);
        System.out.println("5th element value: " + scores[4]);

        // Update
        scores[4] = 77;
        System.out.println("scores[4] after update: " + scores[4]);

        // ================================================
        // Part 1.5 -- Out-of-bounds error (#1.2.3)
        // scores has indices 0..4 -- index 1000 doesn't exist
        // ================================================
        System.out.println("\n=== Part 1.5 -- Out of Bounds Error ===");
        System.out.println("scores.length = " + scores.length + "  (valid indices: 0 to 4)");
        System.out.println("Trying to access scores[1000]...");

        try {
            int crash = scores[1000];   // this line causes the error
            System.out.println(crash);  // never reached
        } catch (ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();        // prints the red error -- take screenshot here
        }

        // ================================================
        // Part 1.6 -- Three ways to iterate
        // ================================================
        System.out.println("\n=== Part 1.6 -- Array Traversal ===");

        // Standard for loop -- useful when you need the index
        System.out.print("for loop:          ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // Enhanced for loop -- cleaner when index is not needed
        System.out.print("enhanced for loop: ");
        for (int value : numbers) {
            System.out.print(value + " ");
        }
        System.out.println();

        // While loop
        System.out.print("while loop:        ");
        int i = 0;
        while (i < numbers.length) {
            System.out.print(numbers[i] + " ");
            i++;
        }
        System.out.println();
    }
}