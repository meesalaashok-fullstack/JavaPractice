package com.ramaseeths.numbers;

public class CountDigits {

    static int count(long n) {
        n = Math.abs(n);

        if (n == 0) return 1;

        int count = 0;

        while (n != 0) {
            count++;
            n /= 10;
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(count(12345));
        System.out.println(count(0));
        System.out.println(count(-9876));
        System.out.println(count(100000));
        System.out.println(count(-50));
    }
}
