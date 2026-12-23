package com.ramaseeths.numbers;
//A number whose square ends with the same digits as the original number.
public class Automorphic {

    // Approach 1: String Comparison
    static boolean isAutomorphicString(long n) {
        if (n < 0) return false;

        String num = String.valueOf(n);
        String square = String.valueOf(n * n);

        return square.endsWith(num);
    }

    // Approach 2: Mathematical Logic
    static boolean isAutomorphic(long n) {
        if (n < 0) return false;

        long square = n * n;
        long divisor = 1;

        long temp = n;

        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }

        return square % divisor == n;
    }

    public static void main(String[] args) {
        System.out.println(isAutomorphic(5));
        System.out.println(isAutomorphic(6));
        System.out.println(isAutomorphic(25));
        System.out.println(isAutomorphic(76));
        System.out.println(isAutomorphic(7));
        System.out.println(isAutomorphic(0));
        System.out.println(isAutomorphicString(376));
    }
}
