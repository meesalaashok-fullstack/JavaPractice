package com.ramaseetha.filehandling.bufferedstreams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountLines {
    public static void main(String[] args) {

        int count = 0;

        try (BufferedReader br =
                     new BufferedReader(new FileReader("data2.txt"))) {

            while (br.readLine() != null) {
                count++;
            }

            System.out.println("Total lines: " + count);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
