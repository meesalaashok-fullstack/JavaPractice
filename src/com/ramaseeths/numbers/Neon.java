package com.ramaseeths.numbers;
//A number is Neon if the sum of the digits of its square equals the original number.
public class Neon {

    static boolean isNeon(int n) {
        if (n < 0) return false;

        long square = (long) n * n;
        int sum = 0;

        while (square != 0) {
            sum += square % 10;
            square /= 10;
        }

        return sum == n;
    }

    public static void main(String[] args) {
        System.out.println(isNeon(9));
        System.out.println(isNeon(1));
        System.out.println(isNeon(0));
        System.out.println(isNeon(10));
    }
}
