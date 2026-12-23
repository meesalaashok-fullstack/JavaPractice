package com.ramaseeths.numbers;

public class LargestOf3Numbers {

    static int largest(int a, int b, int c) {
        if (a >= b && a >= c) return a;
        else if (b >= a && b >= c) return b;
        else return c;
    }
//     return Math.max(a, Math.max(b, c));

    public static void main(String[] args) {
        System.out.println(largest(10, 20, 30));
        System.out.println(largest(50, 20, 30));
        System.out.println(largest(-5, -2, -9));
        System.out.println(largest(7, 7, 3));
        System.out.println(largest(100, 200, 150));
    }
}
