package com.labs.week4;
//@Author: Dorcas McNeill
//@Date: 9/9/2026
//@Purpose: 

import java.util.ArrayList;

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
        




    }




}
