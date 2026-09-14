package com.labs.week4;
//@Author: Dorcas McNeill
//@Date: 9/9/2026
//@Purpose: 

import java.util.ArrayList;
import java.util.Collections;
// javac -d bin com/labs/week4/*.java
// java -cp bin com.labs.week4.Main

public class Main {
    

    public static void main(String[] args){
        
        ArrayList<String> students = new ArrayList<String>();

        //Add 8 names to ArrayList
        students.add("Sarah");
        students.add("John");
        students.add("Taylor");
        students.add("Trent");
        students.add("Michael");
        students.add("Rachel");
        students.add("Amber");
        students.add("Jane");

        //Print using for loop
        System.out.println("Student Names:");
        for(int i = 0; i < students.size(); i++){
            //Prints student at current index
            System.out.println(students.get(i));
        }
        //The traditional for loop allows you to access the index
        //This matters if you need to modify a specfic element in the ArrayList
        
        //Print using enhanced for loop
        System.out.println("Student Names:");
        for(String student : students){
            //Prints current student
            System.out.println(student);
        }

        //Testing studentExists method
        System.out.println("Testing Search Method:");
        System.out.println("Is  Rachel in the student list? " + EnrollmentTracker.studentExists(students, "Rachel"));
        System.out.println("Is Tom in the student list? " + EnrollmentTracker.studentExists(students, "Tom"));

        //Remnoving (middle) student from list
        EnrollmentTracker.removeStudent(students, "Trent");
        //Display list after removal
        System.out.println("After removing student from middle of the list: " + students);

        //Removing first student
        EnrollmentTracker.removeStudent(students,"Sarah");
        //Display list after removal
        System.out.println("After removing student from beginning of the list: " + students);

        //Removing last student
        EnrollmentTracker.removeStudent(students, "Jane");
        //Display list after removal
        System.out.println("After removing student from end of the list: " + students);

        //Adding student to list that already exists
        EnrollmentTracker.addStudent(students,"Amber");

        //Adding student that doesn't exist
        EnrollmentTracker.addStudent(students,"Alex");

        //Display list after add attempts
        System.out.println("After adding students: " + students);

        //Adding duplicate names 
        students.add("Alex");
        students.add("Michael");

        //Count name occurences 
        //Alex appears multiple times
        System.out.println("Alex appears " + EnrollmentTracker.countOccurrences(students, "Alex") + " times.");

        //John appears once
        System.out.println("John appears " + EnrollmentTracker.countOccurrences(students, "John") + " time.");

        //Alice appears 0 times
        System.out.println("Alice appears " + EnrollmentTracker.countOccurrences(students, "Alice") + " times.");

        //Sorting list alphabetically
        Collections.sort(students);
        System.out.println("After sorting: " + students);


    }




}
