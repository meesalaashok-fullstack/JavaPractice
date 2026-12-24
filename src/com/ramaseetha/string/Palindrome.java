package com.ramaseetha.string;

public class Palindrome {
    public static void main(String[] args) {

        String str = "madam";

        String reverse = new StringBuilder(str).reverse().toString();

        if (str.equals(reverse)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        // Approach 2: Two pointers
        int left = 0;
        int right = str.length() - 1;
        boolean palindrome = true;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                palindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }
}
