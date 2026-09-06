package com.labs.week3;
//@Author: Dorcas McNeill
//@Date: 8/31/2026
//@Purpose: Reusable generic storage class

import java.util.ArrayList;

public class Storage<T> {
    
    private ArrayList<T> items;
    private int count = 0;

    //Constructor that creates ArrayList
    public Storage(int size){
        //Initialize Array with specified size
         items = new ArrayList<>(size); 
        
    }

    public void add(T item){
        //Add item to array
        items.add(item);
        count++; //Increase number of stored item
    }

    public T get(int index){
        //return item
        return items.get(index);
    }

    public int size(){
        //Return the number of items in the array 
        return count;
    }







}
