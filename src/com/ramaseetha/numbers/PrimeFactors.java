package com.ramaseeths.numbers;

public class PrimeFactors {

    static void primeFactors(int n) {
        if (n < 2) {
            System.out.println("No prime factors");
            return;
        }

        for (int i = 2; i <= n / i; i++) {
            while (n % i == 0) {
                System.out.print(i + " ");
                n /= i;
            }
        }

        if (n > 1) {
            System.out.print(n);
        }

        System.out.println();
    }

    public static void main(String[] args) {
        primeFactors(60);
        primeFactors(100);
        primeFactors(13);
        primeFactors(1);
        primeFactors(84);
    }
}
