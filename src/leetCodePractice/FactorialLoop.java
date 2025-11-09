package leetCodePractice;

/*
 * 520. Find the Factorial of a Number
  	Write a program to calculate the factorial of a given number using loops.
	Input: n = 5
	Output: 120 (5! = 5 x 4 x 3 x 2 x 1)
	Input: n = 2
	Output: 2
	Constraints
	0 <= n <= 20
  */

public class FactorialLoop {

	public static void main(String[] args) {
		int result = solve(5);
		System.out.println(result);

	}
	
	public static int solve(int n) {
		
		int fact = 1;
		for(int i = 1; i<=n;i++) {
		  fact = fact*i; 	
		}
		return fact;
	}

}

//5! = 5 x 4 x 3 x 2 x 1
