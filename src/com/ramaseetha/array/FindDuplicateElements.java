package com.ramaseetha.array;
import java.util.*;

public class FindDuplicateElements {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 10, 50};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        System.out.println(duplicates);
    }
}
