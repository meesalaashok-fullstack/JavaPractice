package com.ramaseetha.string;

public class Pangram {
    public static void main(String[] args) {

        String str = "The quick brown fox jumps over the lazy dog"
                .toLowerCase();

        boolean[] alphabet = new boolean[26];

        for (char ch : str.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                alphabet[ch - 'a'] = true;
            }
        }

        boolean pangram = true;

        for (boolean present : alphabet) {
            if (!present) {
                pangram = false;
                break;
            }
        }

        System.out.println(pangram ? "Pangram" : "Not Pangram");
    }
}
