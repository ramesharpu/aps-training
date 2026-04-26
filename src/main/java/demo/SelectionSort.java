package demo;

/**
 * This program demonstrates Selection Sort algorithm.
 * It sorts an integer array in ascending order.
 */
public class SelectionSort {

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

        // Selection Sort logic
        for (int i = 0; i < n; i++) {
            int minIndex = i;

            // Find the smallest element in remaining array
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Swap current element with smallest found
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        // Printing sorted array
        System.out.println("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}