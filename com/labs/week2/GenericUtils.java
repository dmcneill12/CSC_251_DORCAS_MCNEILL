package com.labs.week2;
//@Author: Dorcas McNeill
//@Date: 8/24/2026
//@Purpose: Implement 3 methods using Generics to represent reusable code

import java.util.List;
public class GenericUtils {
    

    //Print List passed into method
    public static <T> void printList(List<T> list){
        for (T value : list){
            //Print current item/value from list
            System.out.println(value);
        }
    }  

    //retrieve last element in list
    public static <T> T getLast(List<T> list){
        //<T> Declares method is generic, T says method will return a value of type T

        //Ensure list isn't empty
        if(list.isEmpty()){
            return null;
        }

        int lastValue = list.size() - 1;
        return list.get(lastValue);

    } 

    //Store list in an Array
    public static <T> Object[] setList(List<T> list){
        //Convert list into an object array 
        Object[] values = list.toArray();
        //Return as array
        return values;
        
    }














}
