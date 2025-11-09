package com.array;

public class Sum {

	public static void main(String[] args) {
		
		int arr[] = {10,20,30,40,50};
				
		Add(arr);
	}

	
	public static void Add(int [] arr) {
		
		int sum = 0;
		
		for(int i =0;i<arr.length;i++)
		{
			sum+=arr[i];
			
			
		}
		System.out.println("Sum of Array Values: "+ sum);
		
	}
}
