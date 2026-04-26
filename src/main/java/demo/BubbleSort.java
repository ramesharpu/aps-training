package demo;

/**
 * This program demonstrates Bubble Sort algorithm.
 * It sorts an integer array in ascending order.
 */
public class BubbleSort {

    public static void main(String[] args) {

        // Initial array
        int[] arr = {5, 8, 3, 4, 1};

        System.out.println("Original array: ");

        // Printing original array
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        int n = arr.length;

        // Bubble Sort logic
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Printing sorted array
        System.out.println("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}