package com.ramaseetha.filehandling;

import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        File file = new File("data2.txt");

        try {
            if (file.createNewFile()) {
                System.out.println("File created");
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            System.out.println("Unable to create file");
        }
    }
}
