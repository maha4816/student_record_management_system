package com.io;

import java.io.Serializable;

public class Student implements Serializable {

    int id;
    String name;
    double marks;
    transient String password; // will NOT be saved

    // Constructor
    public Student(int id, String name, double marks, String password) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.password = password;
    }

    // toString()
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', marks=" + marks + ", password=" + password + "}";
    }
}

