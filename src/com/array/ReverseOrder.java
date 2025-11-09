package com.array;

public class ReverseOrder {

	public static void main(String[] args) {
		solution(1);
	}

	public static void solution(int n) {

		int mul = 10;
		while (mul > 0) {
			
			int ans = n * mul;
			
			System.out.println(ans +" ");
			
			mul --;

		}
		System.out.println();
	}
}
