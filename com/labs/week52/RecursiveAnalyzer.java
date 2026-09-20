package com.labs.week52;
//@Author: Dorcas McNeill
//@Date: 9/14/2026
//@Purpose: Implement recursive method printArrayList() to print ArrayList of integers

import java.util.ArrayList;

// javac -d bin com/labs/week52/*.java
// java -cp bin com.labs.week52.RecursiveAnalyzer

public class RecursiveAnalyzer {
    
    public static void main(String[] args){


        ArrayList<Integer> numbers = new ArrayList<>();

        //Add 20 numbers to ArrayList
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);     
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);
        numbers.add(9);
        numbers.add(10);
        numbers.add(11);    
        numbers.add(12);
        numbers.add(13);
        numbers.add(14);
        numbers.add(15);
        numbers.add(16);
        numbers.add(17);
        numbers.add(18);
        numbers.add(19);
        numbers.add(20);

        //Print numbers
        System.out.println("Numbers: " + numbers);

        //Call recursive method
        printArrayList(numbers, 0);




    }

    //Recursive method to print ArrayList
    public static void printArrayList(ArrayList<Integer> list, int index){

        if (index >= list.size()){
            return; //Base case. returns when index is out of bounds 
        }
        System.out.println(list.get(index));

        printArrayList(list, index + 1);//Print next num in ArrayList

    }





}
