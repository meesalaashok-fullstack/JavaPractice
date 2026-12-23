package com.ramaseeths.numbers;

public class Fibonacci {

    static void fibonacciLoop(int terms) {
        long a = 0, b = 1;

        for (int i = 0; i < terms; i++) {
            System.out.print(a + " ");

            long next = a + b;
            a = b;
            b = next;
        }

        System.out.println();
    }

//    Recursion --> return fibonacciRecursion(n - 1) + fibonacciRecursion(n - 2);

    public static void main(String[] args) {
        fibonacciLoop(10);
        fibonacciLoop(1);
        fibonacciLoop(0);
        fibonacciLoop(15);
    }
}
