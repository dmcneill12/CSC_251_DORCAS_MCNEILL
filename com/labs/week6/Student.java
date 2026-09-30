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
    @Override //Override is used to indicate that this method is intended to override a method in the superclass
    // Overide the toString method to provide a string representation of the student object
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Major: " + major + ", GPA: " + gpa;
    }
}
//Java annotations are used to provide additional information about the code. In this case, the @Override annotation is used to indicate that the toString method is intended to override a method in the superclass.
// The @Override annotation is a way to tell the compiler that the method is intended to override a method in the superclass. This helps catch errors if the method signature does not match any method in the superclass.
// In this case, the toString method is overridden to provide a meaningful string representation of the Student object, which is useful for debugging and logging purposes.
// The @Override annotation is optional, but it is considered a good practice to use it when overriding methods to make the code more readable and to catch potential errors.
// In summary, the @Override annotation is used to indicate that a method is intended to override a method in the superclass, which helps catch errors and makes the code more readable.
// 