package com.ramaseeths.numbers;

public class GCD {

    static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        int min = Math.min(a, b);

        if (a == 0) return b;
        if (b == 0) return a;

        for (int i = min; i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                return i;
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        System.out.println(gcd(12, 18));
        System.out.println(gcd(100, 25));
        System.out.println(gcd(7, 0));
        System.out.println(gcd(-12, 18));
        System.out.println(gcd(17, 19));
        System.out.println(gcd(0, 0));
    }
}
