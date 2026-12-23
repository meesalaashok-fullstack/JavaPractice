package com.ramaseeths.numbers;

public class StrongNumber {

    static int factorial(int n) {
        int fact = 1;

        for (int i = 2; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    static boolean isStrong(int n) {
        if (n < 0) return false;

        int temp = n;
        int sum = 0;

        while (temp != 0) {
            sum += factorial(temp % 10);
            temp /= 10;
        }

        return sum == n;
    }

    public static void main(String[] args) {
        System.out.println(isStrong(145));
        System.out.println(isStrong(2));
        System.out.println(isStrong(123));
        System.out.println(isStrong(0));
        System.out.println(isStrong(40585));
    }
}
