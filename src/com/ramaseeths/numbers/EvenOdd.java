package com.ramaseeths.numbers;

public class EvenOdd {

    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        int[] tests = {10, 7, 0, -4, -9};

        for (int n : tests) {
            System.out.println(n + " -> "
                    + (isEven(n) ? "Even" : "Odd"));
        }
    }
}
