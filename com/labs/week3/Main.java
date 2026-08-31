package com.labs.week3;
//@Author: Dorcas McNeill
//@Date: 8/31/2026
//@Purpose: Main class for generics lab

// javac -d bin com/labs/week3/*.java
// java -cp bin com.labs.week3.Main

public class Main {
 
    //Entry point of program
    public static void main(String[] args){

        //Instantiate Storage Class
        Storage<String> stringStorage = new Storage<>(5);

        //Adding Three Strings
        stringStorage.add("Kiwi");
        stringStorage.add("Pear");
        stringStorage.add("Apricot"); 

        //Print each string using a loop
        for(int i = 0; i <stringStorage.size(); i++){
            System.out.println(stringStorage.get(i));
        }





    }


}
