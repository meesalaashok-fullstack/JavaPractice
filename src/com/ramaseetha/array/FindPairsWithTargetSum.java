package com.ramaseetha.array;

import java.util.*;

public class FindPairsWithTargetSum {
    public static void main(String[] args) {

        int[] arr = {2, 4, 3, 5, 7, 8};
        int target = 10;

        // Approach 1: Nested loops
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " + " + arr[j]);
                }
            }
        }

        // Approach 2: HashSet
        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            int complement = target - num;

            if (seen.contains(complement)) {
                System.out.println(complement + " + " + num);
            }

            seen.add(num);
        }
    }
}
