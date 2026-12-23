package com.ramaseeths.numbers;

public class Swap {

    // Approach 1: Using Temporary Variable
    static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;

        System.out.println(a + " " + b);
    }

//    Approach 2: Arithmetic
//    a = a + b;
//    b = a - b;
//    a = a - b;

//    Approach 3: XOR
//    a = a ^ b;
//    b = a ^ b;
//    a = a ^ b;

    public static void main(String[] args) {
        swap(10, 20);
    }
}
