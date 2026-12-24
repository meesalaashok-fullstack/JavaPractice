package com.ramaseetha.array;

import java.util.Arrays;

public class CheckArraySorted {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        // Approach 1: Loop
        boolean sorted = true;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                sorted = false;
                break;
            }
        }

        System.out.println(sorted ? "Sorted" : "Not Sorted");

        // Approach 2: Compare with sorted copy
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);

        System.out.println(Arrays.equals(arr, copy)
                ? "Sorted"
                : "Not Sorted");
    }
}
