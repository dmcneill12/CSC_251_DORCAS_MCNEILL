package com.labs.week1;
//@Author:Dorcas McNeill
//@Date: 8/19/2026
//@Purpose: This class stores information for each student and their courses
import java.util.ArrayList; //Allows us to use ArrayList to store multiple courses for students

public class Student {

    //Student class represents individual student

    //Storing student information
    //Variables are private to ensure encapsulation
    private int id;
    private String name;
    private String major;


    //Store enrolled courses in ArrayList to hold multiple courses
    private ArrayList<String> courses;


    
    //The Constructor receives the parameters id, name, and major and is used to initialize the Student object's fields.
    public Student(int id, String name, String major){
        this.id = id;
        this.name = name;
        this.major = major;

        //Empty String ArrayList to store courses for students
        this.courses = new ArrayList<>();
    }
  
    //This method adds to the students list of courses
    public void addCourse(String course) {
        courses.add(course);
    }

    //This method returns the students info as a string
    public String getInfo(){ 
        return "Student ID: " + id + ", name:" + name + ", major: " + major + ", courses: " + courses;
    }

    //This method returns the students id for searching purposes
    public int getStudentId(){
    return id;
    }
    
}
