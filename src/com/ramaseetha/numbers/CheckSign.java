package com.ramaseeths.numbers;

public class CheckSign {

    static String checkSign(int n) {
        if (n > 0) return "Positive";
        else if (n < 0) return "Negative";
        else return "Zero";
    }

//    return n > 0 ? "Positive" : n < 0 ? "Negative" : "Zero";

    public static void main(String[] args) {
        int[] tests = {10, -5, 0, 100, -100};

        for (int n : tests) {
            System.out.println(n + " -> " + checkSign(n));
        }
    }
}
