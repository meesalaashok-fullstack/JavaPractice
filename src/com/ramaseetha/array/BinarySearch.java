package com.ramaseetha.array;

public class BinarySearch {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60};
        int target = 40;

        // Approach 1: Iterative Binary Search
        int left = 0;
        int right = arr.length - 1;
        int index = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                index = mid;
                break;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println("Index: " + index);

        // Approach 2: Java Arrays.binarySearch()
        int result = java.util.Arrays.binarySearch(arr, target);

        System.out.println("Index: " + result);
    }
}
