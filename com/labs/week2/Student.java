package com.labs.week2;
//@Author: Dorcas McNeill
//@Date: 8/24/2026
//@Purpose: Store student name and gpas to print 



public class Student {

//Storing Student name and GPA    
private String name;
private double gpa;

//Creates Student object with name & gpa
public Student(String name, double gpa){
    this.name = name;
    this.gpa = gpa;
}

    //Returns student name
    public String getName(){
        return name;
    }

    //Returns student gpa
    public double getGpa(){
        return gpa;
    }

    //Displaying Student object as readable text
    //Without method, value returned is : com.labs.week2.Student@6b95977
    public String toString(){
        return " Student Name: "+ name + ", GPA: " + gpa;
    }

}


    





