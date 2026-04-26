package demo;

/**
 * This program demonstrates binary search on a sorted array.
 * It searches for a target value and prints its index if found.
 */
public class BinarySearch {

    public static void main(String[] args) {

        // Sorted array
        int[] arr = {1, 3, 5, 7, 9};

        // Value to search
        int target = 7;

        int left = 0;
        int right = arr.length - 1;
        int foundIndex = -1;

        // Binary search loop
        while (left <= right) {
            int mid = (left + right) / 2;

            // Check middle element
            if (arr[mid] == target) {
                foundIndex = mid;
                break;
            } 
            else if (arr[mid] < target) {
                left = mid + 1; // Search right half
            } 
            else {
                right = mid - 1; // Search left half
            }
        }

        // Print result
        if (foundIndex != -1) {
            System.out.println("Element found at index: " + foundIndex);
        } else {
            System.out.println("Element not found");
        }
    }
}