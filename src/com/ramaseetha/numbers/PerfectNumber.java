package com.ramaseeths.numbers;

public class PerfectNumber {

    // Approach 1: Basic Loop
    static boolean isPerfect(int n) {
        if (n <= 1) return false;

        int sum = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }

        return sum == n;
    }

    // Approach 2: Optimized Divisor Pairs
    static boolean isPerfectOptimized(int n) {
        if (n <= 1) return false;

        int sum = 1;

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                sum += i;

                if (i != n / i) {
                    sum += n / i;
                }
            }
        }

        return sum == n;
    }

    public static void main(String[] args) {
        System.out.println(isPerfect(6));
        System.out.println(isPerfect(28));
        System.out.println(isPerfect(12));
        System.out.println(isPerfect(1));
        System.out.println(isPerfect(496));
        System.out.println(isPerfectOptimized(8128));
    }
}
