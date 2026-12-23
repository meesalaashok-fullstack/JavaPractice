package com.ramaseetha.filehandling.bytestream;

import java.io.FileInputStream;
import java.io.IOException;

//Byte streams are used to read and write data in the form of bytes (8 bits).
public class Fileinputstream {
    public static void main(String[] args) {

        try (FileInputStream fis =
                     new FileInputStream("data.txt")) {

            int data;

            while ((data = fis.read()) != -1) {
                System.out.print((char) data);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}
