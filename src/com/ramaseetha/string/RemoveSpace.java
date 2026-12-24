package com.ramaseetha.string;

public class RemoveSpace {
    public static void main(String[] args) {

        String str = "Java Programming Language";

        // Approach 1: replaceAll
        System.out.println(str.replaceAll("\\s", ""));

        // Approach 2: Using loop
        String result = "";

        for (char ch : str.toCharArray()) {
            if (!Character.isWhitespace(ch)) {
                result += ch;
            }
        }

        System.out.println(result);
    }
}
