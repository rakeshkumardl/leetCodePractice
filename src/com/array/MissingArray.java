package com.array;

public class MissingArray {
	public static void main(String[] args) {
		
		int arr[] = {1,2,3,5};
		
		for (int i = 0 ; i<arr.length;i++)
		{
			
			if(arr[i] == arr[i])
			{
			System.out.println(arr[i]);
			
			}
			else {
				System.out.println("not in array" +arr[i]);
			}
		}
	}

}
