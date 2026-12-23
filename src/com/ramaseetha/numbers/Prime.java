package com.ramaseeths.numbers;

public class Prime {

    static boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPrime(2));
        System.out.println(isPrime(7));
        System.out.println(isPrime(1));
        System.out.println(isPrime(0));
        System.out.println(isPrime(-5));
        System.out.println(isPrime(97));
        System.out.println(isPrime(100));
    }
}
