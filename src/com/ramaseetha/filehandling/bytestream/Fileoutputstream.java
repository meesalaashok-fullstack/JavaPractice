package com.ramaseetha.filehandling.bytestream;

import java.io.FileOutputStream;
import java.io.IOException;

public class Fileoutputstream {
    public static void main(String[] args) {

        String data = "Rama Seetha Lava Kusha";

        try (FileOutputStream fos =
                     new FileOutputStream("data.txt")) {

            fos.write(data.getBytes());

            System.out.println("Data written successfully");

        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }
}
