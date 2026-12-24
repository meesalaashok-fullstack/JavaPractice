package com.ramaseetha.filehandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
    transient String password;

    Employee(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }
}
public class Serialization {
    public static void main(String[] args) {

        Employee emp = new Employee(101, "RamaSeetha", "Rama@123");

        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream("employee.ser"))) {

            out.writeObject(emp);

            System.out.println("Serialization completed");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
