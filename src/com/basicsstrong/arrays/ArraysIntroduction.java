package com.basicsstrong.arrays;

public class ArraysIntroduction {

	public static void main(String[] args) {
		
		int [] x = new int[3];
		
		System.out.println(x.getClass().getName());
		
		x[0] = 4;
		x[1] = 5;
		x[2] = 6;
		
		for (int i = 0;i<x.length;i++)
		{
			System.out.println(x[i]);
		}
		
		

	}

}
