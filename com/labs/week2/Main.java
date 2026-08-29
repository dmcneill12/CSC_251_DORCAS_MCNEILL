package com.labs.week2;
//@Author: Dorcas McNeill
//@Date: 8/24/2026
//@Purpose: Main class to the generics program

import java.util.ArrayList; //Allows program to use ArrayList class

public class Main {
    
// javac -d bin com/labs/week2/*.java
// java -cp bin com.labs.week2.Main

//Entry point of the program    
public static void main(String[] args){

//Creates ArrayList of names that holds String Type
ArrayList<String> namesList = new ArrayList<>();


//Adding student names
namesList.add("Sarah");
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

System.out.println("Student Names:");
//Enhanced for loop to print student names
for(String name : namesList){

    System.out.println(name);
}

System.out.println("Student GPA's");
//Enhanced for loop to print student gpas
for(Double gpa : gpaList){
    System.out.println(gpa);
}
//Using ArrayList without generics allows for insertion of any object data type


//Test Generic Class with String
Box<String> boxString = new Box<String>();
boxString.add("Hello World!");//Add String
System.out.println("String Box: " + boxString.get()); //Retrieves and prints string box

//Test Generic class with integer
Box<Integer> boxInt = new Box<>();
boxInt.add(25); //Add int 
System.out.println("Integer Box: " + boxInt.get()); //Retrieves and print int box


//Test Generic class with student object
Box<Student> boxStudent = new Box<>();
boxStudent.add(new Student("Jane", 3.9)); //Add student object 
System.out.println("Student Box: " + boxStudent.get()); //Retrieves and prints student object box




}







}
