package com.ramaseeths.numbers;

public class Armstrong {

    static boolean isArmstrong(int n) {
        if (n < 0) return false;

        int digits = String.valueOf(n).length();
        int temp = n;
        long sum = 0;

        while (temp != 0) {
            int digit = temp % 10;
            sum += power(digit, digits);
            temp /= 10;
        }

        return sum == n;
    }

    static long power(int digit, int exponent) {
        long result = 1;

        for (int i = 0; i < exponent; i++) {
            result *= digit;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(isArmstrong(153));
        System.out.println(isArmstrong(370));
        System.out.println(isArmstrong(9474));
        System.out.println(isArmstrong(123));
        System.out.println(isArmstrong(0));
        System.out.println(isArmstrong(1));
    }


}
