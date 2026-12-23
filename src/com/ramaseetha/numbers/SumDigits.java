package com.ramaseeths.numbers;

public class SumDigits {

    static int sum(long n) {
        n = Math.abs(n);

        int sum = 0;

        while (n != 0) {
            sum += n % 10;
            n /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sum(12345));
        System.out.println(sum(0));
        System.out.println(sum(-987));
    }
}
