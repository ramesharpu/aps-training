package demo;

/**
 * This program demonstrates Merge Sort algorithm.
 * It sorts an integer array in ascending order using divide and conquer.
 */
public class MergeSort {

    // Main merge sort function
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            // Divide array into two halves
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // Merge sorted halves
            merge(arr, left, mid, right);
        }
    }

    // Merge two sorted subarrays
    public static void merge(int[] arr, int left, int mid, int right) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        // Compare and merge elements
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy remaining elements from left side
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy remaining elements from right side
        while (j <= right) {
            temp[k++] = arr[j++];
        }

        // Copy sorted elements back to original array
        for (int p = 0; p < temp.length; p++) {
            arr[left + p] = temp[p];
        }
    }

    // Main method
    public static void main(String[] args) {

        int[] arr = {5, 2, 9, 1, 6};

        System.out.println("Original Array:");
        for (int x : arr) {
            System.out.print(x + " ");
        }

        mergeSort(arr, 0, arr.length - 1);

        System.out.println("\n\nSorted Array:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}