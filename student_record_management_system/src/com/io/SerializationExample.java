package com.io;

import java.io.FileOutputStream;
import java.io.BufferedOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class SerializationExample {
    public static void main(String[] args) {

        try {
            ArrayList<Student> list = new ArrayList<>();

            list.add(new Student(101, "John", 85.5, "pass123"));
            list.add(new Student(102, "Ravi", 90.0, "pass456"));
            list.add(new Student(103, "Anu", 88.0, "pass789"));

            ObjectOutputStream oos = new ObjectOutputStream(
                    new BufferedOutputStream(
                            new FileOutputStream("students.ser")));

            oos.writeObject(list);
            oos.close();

            System.out.println("Serialization done!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
