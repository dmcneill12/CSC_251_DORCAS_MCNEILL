package com.labs.week3;
//@Author: Dorcas McNeill
//@Date: 8/31/2026
//@Purpose: Main class for generics lab

// javac -d bin com/labs/week3/*.java
// java -cp bin com.labs.week3.Main

public class Main {
 
    //Entry point of program
    public static void main(String[] args){

        //Instantiate storage class that holds strings
        Storage<String> stringStorage = new Storage<>(5);

        //Add three strings 
        stringStorage.add("Kiwi");
        stringStorage.add("Pear");
        stringStorage.add("Apricot"); 
        //stringStorage.add(24); Compiler error. Invalid data type cannot be added and code will not compile

        //Display each string using for loop
        for(int i = 0; i <stringStorage.size(); i++){
            //Gets string at the specified index and prints to console
            System.out.println(stringStorage.get(i));
        }

        //Instantiate storage class that holds integers
        Storage<Integer> intStorage = new Storage<>(5);

        //Add five integers
        intStorage.add(15);
        intStorage.add(25);
        intStorage.add(35);
        intStorage.add(45);
        intStorage.add(55);
        //intStorage.add("65"); Compiler error. The compiler catches the attempt of invalid data type and prevents the program from compiling.

        //Display each integer using for loop
        for(int i = 0; i <intStorage.size(); i++){
            //Gets integer at specified index and prints to console
            System.out.println(intStorage.get(i));
        }


        //Create array of strings to be displyed using ArrayPrinter class
        String[] fruit = {"Pineapple", "Apple","Grapes"};
        ArrayPrinter.printArray(fruit);

        //Create array of integers to be displayed using ArrayPrinter class
        Integer[] nums ={ 100, 200, 300, 400};
        ArrayPrinter.printArray(nums);

        //Create array of doubles to be displayed using the ArrayPrinter class
        Double[] doubleNums = { 5.5, 6.5, 7.5, 8.5};
        ArrayPrinter.printArray(doubleNums);




    }


}
