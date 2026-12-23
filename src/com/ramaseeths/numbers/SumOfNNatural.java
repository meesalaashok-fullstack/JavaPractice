package com.ramaseeths.numbers;

public class SumOfNNatural {

    // Approach 1: Loop
    static long sumLoop(int n) {
        long sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }

//    Approach 2: Mathematical Formula
//    return (long) n * (n + 1) / 2;

    public static void main(String[] args) {
        System.out.println(sumLoop(10));
        System.out.println(sumLoop(0));
        System.out.println(sumLoop(1));
    }
}
