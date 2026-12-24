package com.ramaseetha.string;

public class ReplaceMultiSpaceWithSingle {
    public static void main(String[] args) {

        String str = "Java   is    a    programming   language";

        // Approach 1
        System.out.println(str.replaceAll("\\s+", " ").trim());

        // Approach 2
        StringBuilder result = new StringBuilder();
        boolean previousSpace = false;

        for (char ch : str.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                if (!previousSpace) {
                    result.append(' ');
                }
                previousSpace = true;
            } else {
                result.append(ch);
                previousSpace = false;
            }
        }

        System.out.println(result.toString().trim());
    }
}
