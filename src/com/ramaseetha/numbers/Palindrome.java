package com.ramaseeths.numbers;

public class Palindrome {

    static boolean isPalindrome(long n) {
        if (n < 0) return false;

        long original = n;
        long reverse = 0;

        while (n != 0) {
            reverse = reverse * 10 + n % 10;
            n /= 10;
        }

        return original == reverse;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(121));
        System.out.println(isPalindrome(123));
        System.out.println(isPalindrome(0));
        System.out.println(isPalindrome(-121)); // false
        System.out.println(isPalindrome(1221));
    }
}
