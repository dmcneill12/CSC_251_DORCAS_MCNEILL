package com.labs.week6;
//@Author: Dorcas McNeill
//@Date: 9/23/2026
//@Purpose: this class stores student id, name, major, and gpa
public class Student {

    //Store student info
    int id;
    String name;
    String major;
    double gpa;

    //Create student object with given info
    public Student(int id, String name, String major, double gpa) {
        this.id = id;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
    }
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Major: " + major + ", GPA: " + gpa;
    }
}
