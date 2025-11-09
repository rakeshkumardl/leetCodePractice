package com.basicsstrong.arrays;

public class ArraysDemo {
	
	public static void main(String[] args) {
		
		int [] x;
//		x = {1,2,3};
		int y[] = {1,2,3,4,5};
		
		int z [] = new int [2];
		System.out.println(z[0]);
		System.out.println(z[1]);
		
		z[0] = 10;
		z[1] = 20;
		
//		for(int i =0;i<z.length;i++)
		for(int ele : z)
		{
			System.out.println(ele);
		}
		
		int a [][] ;
		
		int b [][] = new int [2][];
		System.out.println(b[0]);
	}

}
