package com.labs.week3;
//@Author: Dorcas McNeill
//@Date: 8/31/2026
//@Purpose: Main class for generics lab

// javac -d bin com/labs/week3/*.java
// java -cp bin com.labs.week3.Main

public class Main {
 
    //Entry point of program
    public static void main(String[] args){

        //Instantiate storage class using strings
        Storage<String> stringStorage = new Storage<>(5);

        //Add three strings 
        stringStorage.add("Kiwi");
        stringStorage.add("Pear");
        stringStorage.add("Apricot"); 

        //Print each string using for loop
        for(int i = 0; i <stringStorage.size(); i++){
            System.out.println(stringStorage.get(i));
        }

        //Instantiate storage class using integers
        Storage<Integer> intStorage = new Storage<>(5);

        //Add five integers
        intStorage.add(15);
        intStorage.add(25);
        intStorage.add(35);
        intStorage.add(45);
        intStorage.add(55);
        //intStorage.add("65"); Compiler error. The compiler catches the attempt of invalid data type and prevents the program from compiling.

        //Print each integer using for loop
        for(int i = 0; i <intStorage.size(); i++){
            System.out.println(intStorage.get(i));
        }






    }


}
