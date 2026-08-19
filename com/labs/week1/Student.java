package com.labs.week1;
//@Author:Dorcas McNeill
//@Date: 8/19/2026
//@Purpose: This class holds information for each student and their courses
import java.util.ArrayList;

public class Student {
    //Storing student information 
    private int id;
    private String name;
    private String major;
    private ArrayList<String> courses;

//This method adds to the students list of courses
public void addCourse(String course){

    courses.add(course);
}
//This method returns the students information
public String getInfo(){ 
    return "Student ID: " + id + ", name:" + name + ", major: " + major + ", courses: " + courses;
}
//This method gets the students ID
public int getId(){
    return id;
}

public static void main(String[] args) {




}

    
}
