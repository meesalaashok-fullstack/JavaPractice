package com.ramaseeths.numbers;

public class EvenOddDigits {

    static int[] countDigits(long n) {
        n = Math.abs(n);

        int even = 0;
        int odd = 0;

        if (n == 0) {
            return new int[]{1, 0};
        }

        while (n != 0) {
            int digit = (int) (n % 10);

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            n /= 10;
        }

        return new int[]{even, odd};
    }

    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(countDigits(123456)));
        System.out.println(java.util.Arrays.toString(countDigits(222)));
        System.out.println(java.util.Arrays.toString(countDigits(13579)));
        System.out.println(java.util.Arrays.toString(countDigits(0)));
        System.out.println(java.util.Arrays.toString(countDigits(-1234)));
    }
}
