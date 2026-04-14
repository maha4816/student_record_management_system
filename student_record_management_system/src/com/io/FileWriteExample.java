package com.io;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriteExample {
    public static void main(String[] args) {

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));

            bw.write("101,John,85.5");
            bw.newLine();
            bw.write("102,Ravi,90.0");
            bw.newLine();
            bw.write("103,Anu,88.0");

            bw.close();

            System.out.println("File written successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
