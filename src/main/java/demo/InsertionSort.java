package demo;

/**
 * This program demonstrates Insertion Sort algorithm.
 * It sorts an integer array in ascending order.
 */
public class InsertionSort {

    public static void main(String[] args) {

        // Initial array
        int[] arr = {5, 8, 3, 4, 1};

        System.out.println("Original array: ");

        // Printing original array
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Insertion Sort logic
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        // Printing sorted array
        System.out.println("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}