package leetCodePractice;

import java.util.ArrayList;
import java.util.List;

public class ConditionalMultiplication {

	/*
	 * 519. Conditional Multiplication Table Printer
	Maths Multiplication Table
	Write a program that prints a conditional multiplication table for a given number.
	You are given two integers:
	n — the base number for the multiplication table
	m — the range limit (inclusive) up to which the table should be printed
	Your task is to print only those results from the multiplication table of n (from 1 to m) that satisfy both of the following conditions:
	The product n * i is an even number
	The product n * i is divisible by 4
	Each qualifying line should be printed in the following format: n x i = result
	If no such result exists within the range, print: No qualifying multiples found.
	Input: n = 3, m = 10
	Output: 3 x 4 = 12
             3 x 8 = 24
	Input: n = 5, m = 3
	Output: No qualifying multiples found.
	Constraints:
	1 ≤ n ≤ 100
	1 ≤ m ≤ 100
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sol [] = solve(3,10);
		for (String s : sol) {
            System.out.println(s);
        }
		
//		System.out.println(sol);
//		System.out.println(res);
	}
	
	public static String[] solve(int n, int m) {
        List<String> result = new ArrayList<>();

        for (int i = 1; i <= m; i++) {
            int product = n * i;

            // Check both conditions
            if (isEven(product) && isDivisibleByFour(product)) {
                result.add(n + " x " + i + " = " + product);
            }
        }

        if (result.isEmpty()) {
            return new String[]{"No qualifying multiples found."};
        }

        return result.toArray(new String[0]);
    }

    public static boolean isEven(int num) {
        return (num % 2 == 0);
    }

    public static boolean isDivisibleByFour(int num) {
        return (num % 4 == 0);
    }


}
