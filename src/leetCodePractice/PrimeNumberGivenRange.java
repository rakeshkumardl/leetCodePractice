package leetCodePractice;

import java.util.ArrayList;
import java.util.List;

public class PrimeNumberGivenRange {

    /*
     * Find all prime numbers between L and R (inclusive) that DO NOT contain digit '3'.
     * Constraints: 1 ≤ L ≤ R ≤ 10,000 (but code works beyond that too).
     *
     * Examples:
     *  L=10, R=30  => 11 17 19 29
     *  L=30, R=35  => No valid primes found.
     */

    public static void main(String[] args) {
        // Example runs:
        printResult(10, 30);
        printResult(30, 35);
        printResult(1, 10);
        printResult(2, 2);
    }

    private static void printResult(int L, int R) {
        List<Integer> primes = findPrimesWithoutThree(L, R);
        System.out.print("Input: L = " + L + ", R = " + R + "  =>  Output: ");
        if (primes.isEmpty()) {
            System.out.println("No valid primes found.");
        } else {
            for (int p : primes) {
                System.out.print(p + " ");
            }
            System.out.println();
        }
    }

    public static List<Integer> findPrimesWithoutThree(int L, int R) {
        List<Integer> result = new ArrayList<>();

        if (R < 2 || L > R) {
            return result;
        }

        // Ensure search lower bound is at least 2
        int start = Math.max(L, 2);

        for (int num = start; num <= R; num++) {
            if (isPrime(num) && !containsDigitThree(num)) {
                result.add(num);
            }
        }
        return result;
    }

    // Improved primality check: test up to sqrt(n), skip even numbers after 2
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;

        int limit = (int) Math.sqrt(num);
        for (int i = 3; i <= limit; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Digit-check using arithmetic (doesn't create strings)
    private static boolean containsDigitThree(int num) {
        num = Math.abs(num); // safety if negative numbers ever appear
        if (num == 0) return false; // '0' does not contain '3'
        while (num > 0) {
            if (num % 10 == 3) return true;
            num /= 10;
        }
        return false;
    }
}
