package com.array;

/**
 * 
 */
/**
 * 
 */
public class ArrayLiterals {

	public static void main(String[] args) {

		int arr[] = new int[] {1,2,3,4,5,6,7,8,9,10};
		System.out.println("******ARRAY*******LENGTH***********");
		System.out.println("Length of Array is: "+arr.length);
		System.out.println("******ARRAY*******LENGTH*****Printed******");
		
		for (int i =0 ;i<arr.length;i++)
		{
			System.out.println("Value at index ["+i +"] :"+arr[i]);
		}
		
		System.out.println("************************");
		arr[5] =200;
		
		System.out.println("Value at index [5] :" +arr[5]);
		
		
	}

}
