package com.io;

import java.io.PrintWriter;
import java.io.IOException;

public class PrintWriterExample {
    public static void main(String[] args) {

        try {
            PrintWriter pw = new PrintWriter("output.txt");

            pw.println("STUDENT REPORT");
            pw.println("--------------");
            pw.println("101 John 85.5");
            pw.println("102 Ravi 90.0");
            pw.println("103 Anu 88.0");

            pw.close();

            System.out.println("Report created!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
