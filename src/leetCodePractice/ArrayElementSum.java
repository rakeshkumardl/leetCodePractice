package leetCodePractice;

import javax.print.attribute.standard.MediaSize.Other;

public class ArrayElementSum {
	
	public static void main(String[] args) {
		
		int arr[] = {10,3, 2, 3, 1,2, 4, 5, 5, 6, 4};
		
		int output = solve(arr);
		
		System.out.println(output);
		
	}
	
	
	public static int solve(int[]  input){
		
		
		int sum =0;
		
		for(int i =0 ;i<input.length;i++) {
			
			sum = sum + input[i];
		}
		
		
		return sum;
	}
	
}
