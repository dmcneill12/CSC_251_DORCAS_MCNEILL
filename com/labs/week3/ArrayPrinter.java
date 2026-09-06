package com.labs.week3;
//@Author: Dorcas McNeill
//@Date: 8/31/2026
//@Purpose: This class will loop through the array and print each element 



public class ArrayPrinter {
 

    public static <T> void printArray(T[] array){
        //T must appear before return type (void) so the compiler knows method is generic and uses a type parameter.
        //Compiler replaces T with the actual data type when method is called
        //compiler reads from left to right, so the generic type declaration must appear before return type and before the method can use it
        
        //Loop through array using enhanced for loop
        for( T item : array){
            //Print item
            System.out.println(item);
        }
    }



}
