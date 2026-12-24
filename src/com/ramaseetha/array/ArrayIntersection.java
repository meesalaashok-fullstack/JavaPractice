package com.ramaseetha.array;

import java.util.*;

public class ArrayIntersection {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 2, 3, 5};

        // Approach 1: Nested loops with duplicate prevention
        Set<Integer> result = new HashSet<>();

        for (int num1 : arr1) {
            for (int num2 : arr2) {
                if (num1 == num2) {
                    result.add(num1);
                    break;
                }
            }
        }

        System.out.println(result);

        // Approach 2: HashSet
        Set<Integer> set1 = new HashSet<>();

        for (int num : arr1) {
            set1.add(num);
        }

        Set<Integer> intersection = new HashSet<>();

        for (int num : arr2) {
            if (set1.contains(num)) {
                intersection.add(num);
            }
        }

        System.out.println(intersection);
    }
}
