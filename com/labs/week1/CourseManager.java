package com.labs.week1;
//@Author: Dorcas McNeill
//@Date: 8/19/2026
//@Purpose: This class manages student objects in system. Methods allows students to be added, searched by ID, and displayed

import java.util.ArrayList; //Allows us to use ArrayList to store multiple Student objects
import java.util.List; //Allows us to use List interface to store multiple Student objects
public class CourseManager {
    
//Stores multiple Student objects in list for  courseManagment system
private List<Student> students;

//Constructor creates empty list when CourseManager is created so students can be added to it
public CourseManager(){
    students = new ArrayList<>();
}

//This method adds Student object to students list
public void addStudent(Student s){
    students.add(s);
}

//This method searches Student list by student ID
public Student findStudentById(int id){
    //Loops through student list 
    for(Student student : students){
        
        //Check for ID match
        if(student.getStudentId() == id){
            return student; //Match was found, return Student object
        }
    }
    return null; // Return null if match was not found
}

//This method displays all students in list
public void displayAllStudents()
{
//Check if Student list is empty
if(students.isEmpty()){
System.out.println("No Students currently enrolled.");
} else{
    //Iterate through list and display each student's info
    for(Student student : students){
        System.out.println(student.getInfo());
        System.out.println("-------------------------");
    }
}
}
}





