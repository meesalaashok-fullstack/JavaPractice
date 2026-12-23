package com.ramaseetha.filehandling.characterstream;

import java.io.FileWriter;
import java.io.IOException;

public class Filewriter {
    public static void main(String[] args) {

        try (FileWriter writer =
                     new FileWriter("data1.txt")) {

            writer.write("Rama Seetha");

            System.out.println("File written successfully");

        } catch (IOException e) {
            System.out.println("Unable to write file");
        }
    }
}
