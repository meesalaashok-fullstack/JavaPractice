package com.ramaseetha.string;

public class ConvertLowerUppercase {
    public static void main(String[] args) {

        String str = "Java Programming";

        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());

        // Approach 2: Character conversion
        String upper = "";
        String lower = "";

        for (char ch : str.toCharArray()) {
            upper += Character.toUpperCase(ch);
            lower += Character.toLowerCase(ch);
        }

        System.out.println(upper);
        System.out.println(lower);
    }
}
