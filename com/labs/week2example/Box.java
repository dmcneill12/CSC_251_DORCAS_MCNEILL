package com.labs.week2example;

public class Box<T> {

private T item;

public void set(T item){
    this.item = item;
}

public T get(){
    return item;
}

public static void main(String[] args) {
    Box<String> b = new Box<>();
    b.set("Hello");

    Box<Integer> n = new Box<>();
    n.set(100);
}







}
