package com.ramaseeths.numbers;

import java.math.BigInteger;

public class Factorial {

    // Approach 1: Iterative
    static BigInteger factorialLoop(int n) {
        if (n < 0)
            throw new IllegalArgumentException();

        BigInteger fact = BigInteger.ONE;

        for (int i = 2; i <= n; i++) {
            fact = fact.multiply(BigInteger.valueOf(i));
        }

        return fact;
    }

    // Approach 2: Recursive
    static BigInteger factorialRecursion(int n) {
        if (n < 0)
            throw new IllegalArgumentException();

        if (n <= 1)
            return BigInteger.ONE;

        return BigInteger.valueOf(n)
                .multiply(factorialRecursion(n - 1));
    }

    public static void main(String[] args) {
        System.out.println(factorialLoop(5));
        System.out.println(factorialLoop(0));
        System.out.println(factorialLoop(1));
        System.out.println(factorialLoop(10));
        System.out.println(factorialRecursion(20));
    }
}
