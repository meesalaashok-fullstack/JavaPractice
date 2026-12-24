package com.ramaseetha.array;

public class FindSecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {10, 50, 30, 50, 20};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > largest) {
                secondLargest = largest;
                largest = num;
            }
            else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            throw new IllegalArgumentException(
                    "Second largest distinct element not found");
        }
        System.out.println(secondLargest);
    }
}
