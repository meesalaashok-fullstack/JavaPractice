package com.ramaseetha.filehandling.bufferedstreams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//Used to read text efficiently. It also provides readLine() to read one complete line at a time.
//Can read character by character or line by line
public class Bufferedreader {
    public static void main(String[] args) {

        try (BufferedReader br =
                     new BufferedReader(new FileReader("data2.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File reading failed");
        }
    }
}
