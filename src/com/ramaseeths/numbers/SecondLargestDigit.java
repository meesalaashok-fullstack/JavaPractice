package com.ramaseeths.numbers;

public class SecondLargestDigit {

    static int secondLargest(int n) {
        n = Math.abs(n);

        int largest = -1;
        int second = -1;

        while (n != 0) {
            int digit = n % 10;

            if (digit > largest) {
                second = largest;
                largest = digit;
            } else if (digit > second && digit < largest) {
                second = digit;
            }

            n /= 10;
        }

        return second;
    }

    public static void main(String[] args) {
        System.out.println(secondLargest(58321));
        System.out.println(secondLargest(99987));
        System.out.println(secondLargest(1111));
        System.out.println(secondLargest(102));
        System.out.println(secondLargest(0));
        System.out.println(secondLargest(-9876));
    }
}
