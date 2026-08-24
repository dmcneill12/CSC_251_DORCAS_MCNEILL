package com.labs.week2example;

import java.util.ArrayList;
import java.util.List;


public class Box<T> {

private T item;

public void set(T item){
    this.item = item;
}

public T get(){
    return item;
}

Box<String> b = new Box<>();
b.set("Hello");

Box<Integer> n = new Box<>();
n.set(100);







}
