package com.labs.week3;
//@Author: Dorcas McNeill
//@Date: 8/31/2026
//@Purpose: 

public class Storage<T> {
    
    private T[] items;
    private int count = 0;

    //Constructor
    public Storage(int size){
        //Initialize Array
        items = (T[]) new Object[size];
    }

    public void add(T item){
        //Add item to array
        items[count] = item;
        count++; 
    }

    public T get(int index){
        //return item
        return items[index];
    }

    public int size(){
        return count;
    }







}
