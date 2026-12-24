package com.ramaseetha.array;

public class FindLargestElement {
    public static void main(String[] args) {

        int[] arr = {15, 80, 25, 100, 45};

        // Approach 1: Using loop
        int max = arr[0];

        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Largest: " + max);

        // Approach 2: Using Stream
        int streamMax = java.util.Arrays.stream(arr).max().getAsInt();

        System.out.println("Stream Largest: " + streamMax);
    }
}
