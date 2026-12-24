package com.ramaseetha.array;

public class FindArrayLeaders {
    public static void main(String[] args) {

        int[] arr = {16, 17, 4, 3, 5, 2};

        // Approach 1: Right-to-left traversal
        int maxRight = arr[arr.length - 1];

        System.out.print("Leaders: " + maxRight + " ");

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > maxRight) {
                maxRight = arr[i];
                System.out.print(maxRight + " ");
            }
        }

        System.out.println();

        // Approach 2: Check each element
        for (int i = 0; i < arr.length; i++) {
            boolean leader = true;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] <= arr[j]) {
                    leader = false;
                    break;
                }
            }

            if (leader) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
