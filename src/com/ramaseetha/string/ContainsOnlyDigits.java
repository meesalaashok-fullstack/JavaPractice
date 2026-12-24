package com.ramaseetha.string;

public class ContainsOnlyDigits {
    public static void main(String[] args) {

        String str = "123456";

        // Approach 1
        System.out.println(str.matches("\\d+"));

        // Approach 2
        boolean digitsOnly = !str.isEmpty();

        for (char ch : str.toCharArray()) {
            if (ch < '0' || ch > '9') {
                digitsOnly = false;
                break;
            }
        }

        System.out.println(digitsOnly);
    }
}
