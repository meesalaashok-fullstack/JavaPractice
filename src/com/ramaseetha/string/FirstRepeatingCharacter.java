package com.ramaseetha.string;

import java.util.HashSet;
import java.util.Set;

public class FirstRepeatingCharacter {
    public static void main(String[] args) {
        String str = "Programming";
        Set<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            if (!set.add(ch)) {
                System.out.println(ch);
                return;
            }
        }
        System.out.println("Not found");

    }
}
