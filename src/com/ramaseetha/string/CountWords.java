package com.ramaseetha.string;

public class CountWords {
    public static void main(String[] args) {

        String str = "Java is a programming language";

        // Approach 1
        String[] words = str.trim().split("\\s+");
        System.out.println("Words: " + words.length);

        // Approach 2: Count spaces between words
        int count = 0;
        boolean inWord = false;

        for (char ch : str.toCharArray()) {
            if (!Character.isWhitespace(ch)) {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }

        System.out.println("Words: " + count);
    }
}
