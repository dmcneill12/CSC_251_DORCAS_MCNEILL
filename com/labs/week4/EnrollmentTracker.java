package com.labs.week4;
//@Author: Dorcas McNeill
//@Date: 9/9/2026
//@Purpose: Track student enrollments
import java.util.ArrayList;


public class EnrollmentTracker {
    
    //Check if student exists in ArrayList without using contains method
    public static boolean studentExists(ArrayList<String> list, String name){

        for(String student : list){
            if(student.equals(name)){
                return true;}
        }
        return false;
    } 







}
