package com.labs.week2;
//@Author: Dorcas McNeill
//@Date: 8/24/2026
//@Purpose: Manage list of any type

import java.util.List;
import java.util.ArrayList;
public class DataManager<T> {

    //Creating List that store values of Type T 
    private List<T> items = new ArrayList<>();

    //Adds item to list 
    public void add(T item){
        //Item is added to end of List
        items.add(item);
    }

    //Remove item from list
    public void remove(T item){
        //Remove Specified item from list
        items.remove(item);
    }

    //Return item from specific index
    public T get(int index){ //T type to represent whichever type of data is stored in DataManager
        //Return item at specified index
        return items.get(index);
    }

    //Return number of items in list
    public int getSize(){
        //Return Size
        return items.size();
    }

    //Print all items
    public void printAll(){
        //Loop through every item
        for(T item : items){
            //Print current item
            System.out.println(item);
        }

    }




    
}
