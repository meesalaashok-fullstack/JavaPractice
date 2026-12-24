package com.ramaseetha.array;
//Index of Left sum == Right sum
public class FindEquilibriumIndex {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 2, 2};

        // Approach 1: Total sum
        int totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        int leftSum = 0;
        int equilibriumIndex = -1;

        for (int i = 0; i < arr.length; i++) {

            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {
                equilibriumIndex = i;
                break;
            }

            leftSum += arr[i];
        }

        System.out.println("Equilibrium Index: " + equilibriumIndex);

        // Approach 2: Brute Force
        for (int i = 0; i < arr.length; i++) {
            int left = 0;
            int right = 0;

            for (int j = 0; j < i; j++) {
                left += arr[j];
            }

            for (int j = i + 1; j < arr.length; j++) {
                right += arr[j];
            }

            if (left == right) {
                System.out.println("Brute Force Index: " + i);
                break;
            }
        }
    }
}
