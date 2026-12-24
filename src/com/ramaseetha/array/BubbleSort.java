package com.ramaseetha.array;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {

        int[] arr2 = {50, 10, 40, 20, 30};
        for (int i = 0; i < arr2.length - 1; i++) {
            for (int j = 0; j < arr2.length - 1 - i; j++) {

                if (arr2[j] > arr2[j + 1]) {
                    int temp = arr2[j];
                    arr2[j] = arr2[j + 1];
                    arr2[j + 1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr2));
    }
}
