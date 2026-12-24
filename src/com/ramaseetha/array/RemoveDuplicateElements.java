package com.ramaseetha.array;

import java.util.*;

public class RemoveDuplicateElements {
    public static void main(String[] args) {

        int[] arr = {10, 20, 10, 30, 20, 40};

        // Approach 1: LinkedHashSet
        Set<Integer> set = new LinkedHashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println(set);

        // Approach 2: Array traversal
        int[] temp = new int[arr.length];
        int size = 0;

        for (int num : arr) {
            boolean exists = false;

            for (int i = 0; i < size; i++) {
                if (temp[i] == num) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                temp[size++] = num;
            }
        }

        int[] result = Arrays.copyOf(temp, size);

        System.out.println(Arrays.toString(result));
    }
}
