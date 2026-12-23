package com.ramaseetha.filehandling.bufferedstreams;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Bufferedwriter {
    public static void main(String[] args) {

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter("data2.txt"))) {

            bw.write("Rama");
            bw.newLine();
            bw.write("Seetha");
            bw.newLine();

            System.out.println("Data written");

        } catch (IOException e) {
            System.out.println("Writing failed");
        }
    }
}
