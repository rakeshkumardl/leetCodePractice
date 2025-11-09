package leetCodePractice;

import java.util.Arrays;

public class FilteringEvenElementfromArray {
	
	public static void main(String[] args) {
		int[]  input = {1, 2, 4, 6, 3, 5};
		int res[] =sort(input);
		System.out.println(Arrays.toString(res));

	}
	
	 static int[] sort(int[]  input){
		 
		 int count = 0;
	       
	        // Count the number of even elements
	        for (int num : input) {
	            if (num % 2 == 0) {
	                count++;
	            }
	        }


	        // If no even numbers found, return an empty array
	        if (count == 0) {
	            return new int[0];
	        }


	        // Create a new array to store even numbers
	        int[] result = new int[count];
	        int index = 0;
	       
	        // Populate the result array with even numbers
	        for (int num : input) {
	            if (num % 2 == 0) {
	            	
	            	result[index] = num;
	            	
	            	index++;
	               
	            } 
	           
	        }
	       
	        return result;
	    }

}
