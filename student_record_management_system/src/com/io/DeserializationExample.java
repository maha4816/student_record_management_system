package com.io;

import java.io.FileInputStream;
import java.io.BufferedInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class DeserializationExample {
    public static void main(String[] args) {

        try {
            ObjectInputStream ois = new ObjectInputStream(
                    new BufferedInputStream(
                            new FileInputStream("students.ser")));

            ArrayList<Student> list = (ArrayList<Student>) ois.readObject();

            // Header
            System.out.println("ID    NAME    MARKS    PASSWORD");
            System.out.println("----------------------------------");

            // Data
            for (Student s : list) {
                System.out.println(s.id + "    " + s.name + "    " + s.marks + "    " + s.password);
            }

            ois.close();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
