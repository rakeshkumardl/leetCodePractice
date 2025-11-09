package com.operators;

public class TernaryOperators {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		
		int max = (a>b)? a:b;
		System.out.println(max);
		
		int num =20;
		boolean isEven = (num%2==0)? true:false;
		System.out.println(isEven);
		
		boolean next = (num / 3 == 0)? true:false;
		
		System.out.println(next);
		

	}

}
