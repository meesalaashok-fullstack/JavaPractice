package com.ramaseetha.string;

public class ReverseWords {
    public static void main(String[] args) {

        String str = "Java is Fun";

        // Approach 1
        String[] words = str.split("\\s+");

        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }

        System.out.println();

        // Approach 2
        String[] reversed = str.split(" ");

        StringBuilder sb = new StringBuilder();

        for (int i = reversed.length - 1; i >= 0; i--) {
            sb.append(reversed[i]).append(" ");
        }

        System.out.println(sb.toString().trim());
    }
}
