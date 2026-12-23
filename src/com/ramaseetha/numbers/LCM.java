package com.ramaseeths.numbers;

public class LCM {

    static long lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;

        long x = Math.abs((long) a);
        long y = Math.abs((long) b);

        long max = Math.max(x, y);

        for (long i = max; ; i += max) {
            if (i % x == 0 && i % y == 0) {
                return i;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(lcm(12, 18));
        System.out.println(lcm(5, 7));
        System.out.println(lcm(0, 10));
        System.out.println(lcm(-4, 6));
        System.out.println(lcm(21, 6));
        System.out.println(lcm(4, 6));
    }
}
