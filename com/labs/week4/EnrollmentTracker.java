package com.labs.week4;
//@Author: Dorcas McNeill
//@Date: 9/9/2026
//@Purpose: Track student enrollments
import java.util.ArrayList;


public class EnrollmentTracker {
    
    //Check if student exists in ArrayList without using contains method
    public static boolean studentExists(ArrayList<String> list, String name){
        //Loop through ArrayList
        for(int i = 0; i < list.size(); i++){
            //Check if current student matches search ignroing case
            if (list.get(i).equalsIgnoreCase(name)){
                //Return true if found
                return true;
            }
        }
        //Return false if not found
        return false;
    } 

    //Remove student if found and print confirmation message
    public static void removeStudent(ArrayList<String> list, String name){
        //Loop through ArrayList
        for(int i = 0; i < list.size(); i++){
            //Check if current student matches search ignoring case
            if(list.get(i).equalsIgnoreCase(name)){
                //Remove matched student at current index
                list.remove(i);
                //Print confirmation message
                System.out.println(name + " has been removed from the list.");

                //Exit method after removal
                return;

            }
        }
        //Print if name was not found
        System.out.println(name + "was not found in the list.");
    }

    //Adding student to ArrayList
    public static void addStudent(ArrayList<String> list, String name){
        //Check to see if student exists in list
        if (studentExists(list, name)){
            //Display message if student exists
            System.out.println(name + " is already exists.");
        } else {
            //Adding student to list
            list.add(name);
            //Display confirmation message
            System.out.println(name + " has been added.");
        }
    }

    //Counting name occurences 
    public static int countOccurrences(ArrayList<String> list, String name){
        //Initializing Counter
        int count = 0;
        
        //Loop through students
        for(int i = 0; i < list.size(); i++){
            //Check if name matches ignoring case
            if(list.get(i).equalsIgnoreCase(name)){
                //Increment the counter
                count++;
            }
        }
        //Return total count
        return count;
    }




}
