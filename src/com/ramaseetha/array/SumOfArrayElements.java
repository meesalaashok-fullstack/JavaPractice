package com.ramaseetha.array;

public class SumOfArrayElements {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        // Approach 1: Enhanced for loop
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("Sum: " + sum);

        // Approach 2: Using Java Stream
        int streamSum = java.util.Arrays.stream(arr).sum();

        System.out.println("Stream Sum: " + streamSum);
    }
}
