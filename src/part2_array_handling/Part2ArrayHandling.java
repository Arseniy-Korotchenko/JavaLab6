package part2_array_handling;

import java.util.Random;
import java.util.Scanner;

/**
 * Part 2. Array Handling
 * Methods: inputArray, randomArray, printArray, sum, largest, searchValue.
 */
public class Part2ArrayHandling {

    // ================================================
    // Part 2.1 -- Input array from user
    // Gets length, asks user for each element, returns the filled array.
    // ================================================
    public static int[] inputArray(int length, Scanner sc) {
        int[] arr = new int[length];
        System.out.println("Enter " + length + " integer values:");
        for (int i = 0; i < length; i++) {
            System.out.print("  element [" + i + "]: ");
            arr[i] = Integer.parseInt(sc.nextLine().trim());
        }
        return arr;
    }

    // ================================================
    // Part 2.2 -- Create array with random values (0..99)
    // ================================================
    public static int[] randomArray(int length) {
        Random rng = new Random();
        int[] arr = new int[length];
        for (int i = 0; i < length; i++) {
            arr[i] = rng.nextInt(100);
        }
        return arr;
    }

    // ================================================
    // Part 2.3 -- Print array in readable format
    // ================================================
    public static void printArray(int[] arr) {
        System.out.print("  [ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println(" ]");
    }

    // ================================================
    // Part 2.4 -- Sum of elements (uses inputArray)
    // ================================================
    public static void sumDemo(Scanner sc) {
        System.out.println("--- Part 2.4: Sum of Array ---");
        System.out.print("How many numbers will you enter? ");
        int len = Integer.parseInt(sc.nextLine().trim());

        int[] arr = inputArray(len, sc);

        System.out.print("Your array: ");
        printArray(arr);

        int sum = 0;
        for (int val : arr) {
            sum += val;
        }
        System.out.println("Sum = " + sum);
    }

    // ================================================
    // Part 2.5 -- Largest value (uses randomArray)
    // ================================================
    public static void maxDemo(Scanner sc) {
        System.out.println("--- Part 2.5: Largest Value ---");
        System.out.print("Array length? ");
        int len = Integer.parseInt(sc.nextLine().trim());

        int[] arr = randomArray(len);
        System.out.print("Random array: ");
        printArray(arr);

        // Start with first element, then compare the rest
        int max = arr[0];
        for (int val : arr) {
            if (val > max) max = val;
        }
        System.out.println("Largest value = " + max);
    }

    // ================================================
    // Part 2.6 -- Search: returns index of target, or -1
    // ================================================
    public static int searchValue(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1; // not found
    }

    public static void searchDemo(Scanner sc) {
        System.out.println("--- Part 2.6: Search ---");

        int[] arr = randomArray(10);
        System.out.print("Array: ");
        printArray(arr);

        System.out.print("Which value do you want to find? ");
        int target = Integer.parseInt(sc.nextLine().trim());

        int index = searchValue(arr, target);
        if (index == -1) {
            System.out.println("Value " + target + " not found.");
        } else {
            System.out.println("Value " + target + " found at index [" + index + "].");
        }
    }

    // ================================================
    // main
    // ================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Part 2. Array Handling ===\n");

        sumDemo(sc);
        System.out.println();
        maxDemo(sc);
        System.out.println();
        searchDemo(sc);

        sc.close();
    }
}