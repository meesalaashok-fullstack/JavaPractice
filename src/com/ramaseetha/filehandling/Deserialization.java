package com.ramaseetha.filehandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization {
    public static void main(String[] args) {

        try (ObjectInputStream in =
                     new ObjectInputStream(
                             new FileInputStream("employee.ser"))) {

            Employee emp = (Employee) in.readObject();

            System.out.println(emp.id);
            System.out.println(emp.name);
            System.out.println(emp.password);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
