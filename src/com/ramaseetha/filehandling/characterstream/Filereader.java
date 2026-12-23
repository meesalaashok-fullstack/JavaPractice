package com.ramaseetha.filehandling.characterstream;

import java.io.FileReader;
import java.io.IOException;
//Character streams are designed for reading and writing text.
//They work with characters rather than treating the data as arbitrary binary bytes.

//FileReader and FileWriter use a character encoding. For applications that need an explicitly controlled encoding,
//prefer InputStreamReader/OutputStreamWriter("When reading text files that contain multiple languages or special
// characters, explicitly specifying UTF-8 helps avoid encoding problems.") with a specified charset, or the NIO API.
public class Filereader {
    public static void main(String[] args) {

        try (FileReader reader =
                     new FileReader("data1.txt")) {

            int ch;

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

        } catch (IOException e) {
            System.out.println("Unable to read file");
        }
    }
}
