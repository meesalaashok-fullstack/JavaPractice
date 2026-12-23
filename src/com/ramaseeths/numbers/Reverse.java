package com.ramaseeths.numbers;

public class Reverse {

    static long reverse(long n) {
        long reverse = 0;

        while (n != 0) {
            reverse = reverse * 10 + n % 10;
            n /= 10;
        }

        return reverse;
    }

    public static void main(String[] args) {
        System.out.println(reverse(12345));
        System.out.println(reverse(1200));
        System.out.println(reverse(-456));
    }
}
