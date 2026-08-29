package com.labs.week2;
//@Author: Dorcas McNeill
//@Date:8/25/2026
//@Purpose:


public class Box<T> {

    //T: placeholder for a data type
    //Type is decided when an instance is created
    private T value;
    
  
    //Adds new value to Box
    public void add(T value){
        this.value = value;
    }

    //Removes value from Box
    public void delete(){
        this.value = null;
    }

    //Returns stored item
    public T get(){
        return value;
    }









}
