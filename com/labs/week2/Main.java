package com.labs.week2;
//@Author: Dorcas McNeill
//@Date: 8/24/2026
//@Purpose:

import java.util.ArrayList; //Allows program to use ArrayList class

public class Main {
    


//Entry point of the program    
public static void main(String[] args){

//Creates ArrayList of names that holds String Type
ArrayList<String> namesList = new ArrayList<>();


//Adding student names
namesList.add("Jane");
namesList.add("Taylor");
namesList.add("Amber");
namesList.add("John");
namesList.add("Michael");


//Creates ArrayList of GPA's that holds double type
ArrayList<Double> gpaList = new ArrayList<>();

//Adding student's gpa's
gpaList.add(4.0);
gpaList.add(3.4);
gpaList.add(3.7);
gpaList.add(2.98);
gpaList.add(3.17);

//Enhanced for loop to print student names
for(String name : namesList){

    System.out.println(name);
}

//Enhanced for loop to print student gpas
for(Double gpa : gpaList){
    System.out.println(gpa);
}



}







}
