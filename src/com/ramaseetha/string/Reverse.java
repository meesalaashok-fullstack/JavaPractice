package com.ramaseetha.string;

public class Reverse {
    public static void main(String[] args) {

        String str = "Hello";

        // Approach 1: Using StringBuilder
        String reverse = new StringBuilder(str).reverse().toString();
        System.out.println(reverse);

        // Approach 2: Using loop
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        System.out.println(rev);
    }
}
