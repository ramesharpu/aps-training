package demo;

public class LinearSearch {

	public static void main(String[] args) {
		
		int[] arr = {5, 3, 8, 4};
		int target = 6;
		int found = 0;
		for(int i = 0; i < arr.length; i++) {
			System.out.println("Step #" + (i+1));
            if(arr[i] == target) {
            	System.out.println("Element found at index: " + i);
            	found = 1;
            	break;
            }

		}
		if(found == 0) {
			System.out.println("Element not found in the array.");
		}

	}

}
