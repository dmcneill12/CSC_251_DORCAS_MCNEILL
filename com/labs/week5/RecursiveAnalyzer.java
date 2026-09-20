package com.labs.week5;

//@Author: Dorcas McNeill
//@Date: 9/14/2026
//@Purpose: Implement the recursive method printArrayList()

import java.util.ArrayList;


// javac -d bin com/labs/week5/*.java
// java -cp bin com.labs.week5.RecursiveAnalyzer

public class RecursiveAnalyzer {
    
    public static void main(String[] args){

        ArrayList<String> names = new ArrayList<>();

        //Add 10 names to ArrayList
        names.add("Mary");
        names.add("Joseph");
        names.add("Jane");
        names.add("Alex");
        names.add("Richard");
        names.add("John");
        names.add("Lisa");
        names.add("Mark");
        names.add("Sam");
        names.add("Luke");

        //Print names
        System.out.println("Names: " + names);

        //Call recursive method
        printArrayList(names, 0);

    }

    //Recursive method to print ArrayList
    public static void printArrayList(ArrayList <String> list, int index){

        if (index >= list.size()){
            return; //Base case. returns when index is out of bounds 
        }

        //Print names to console
        System.out.println(list.get(index));

        printArrayList(list, index + 1);//Print next name in ArrayList

    }




}
