package com.labs.week6;
//@Author: Dorcas McNeill
//@Date: 9/23/2026
//@Purpose: this class shows the use of hashmaps for storing/managing information

import java.util.HashMap;

// javac -d bin com/labs/week6/*.java
// java -cp bin com.labs.week6.HashMaps

public class HashMaps {


    public static void main(String[] args){

        //Create HashMap
        HashMap<Integer, String> studentDirectory = new HashMap<>(0);

        //Manually add 5 students
        studentDirectory.put(1, "Sarah");
        studentDirectory.put(2,"Mark");
        studentDirectory.put(3, "Jane");
        studentDirectory.put(4,"John");
        studentDirectory.put(5,"Amber");

        //Print student directory
        for (Integer id : studentDirectory.keySet()){
            System.out.println(id + ": " + studentDirectory.get(id));
        }
        
        //Test find student method
        findStudent(studentDirectory, 3);
        findStudent(studentDirectory, 6); //doesn't exist

        //Test add student method
        addStudent(studentDirectory, 6, "Alex");
        addStudent(studentDirectory, 2, "Emily"); //already exists

        //Test remove student method
        removeStudent(studentDirectory, 4);
        removeStudent(studentDirectory, 7); // doesn't exist

        //Create HashMap for complete Student object
        HashMap<Integer, Student> studentFull = new HashMap<>();

        //Add 4 student objects to HashMap
        studentFull.put(1, new Student(1, "Sarah", "Computer Science", 3.8));
        studentFull.put(2, new Student(2, "Mark", "Mathematics", 3.5));
        studentFull.put(3, new Student(3, "Jane", "English", 3.9));
        studentFull.put(4, new Student(4, "John", "History", 3.2));

        //Look up student by id
        if (studentFull.containsKey(4)){
            System.out.println("Student: " + studentFull.get(4));
        }
        else{
            System.out.println("Student not found.");
        }

    }

    public static void findStudent(HashMap<Integer, String> map, int id){

        //Check if id exists
        if (map.containsKey(id)){
            System.out.println("Student: " + map.get(id));
        }
        else{
            System.out.println("Student not found.");
        }
        
    }

    public static void addStudent(HashMap<Integer, String> map, int id, String name){
    
        //Check if student id exists
        if (map.containsKey(id)){
            System.out.println("Student id already exists.");
        
        }
        else{
            map.put(id, name);
            System.out.println("Student added.");
        }
    }

    public static void removeStudent(HashMap<Integer, String> map, int id){
        //Check if id exists
        if (map.containsKey(id)){
            map.remove(id);
            System.out.println("Student removed.");
        }
        else{
            System.out.println("Student not found.");
        }


    }
}
// put(), get(), containsKey() average time complexty is O(1) constant time
// HashMap is generally faster than ArrayList for searching because it uses keys to locate the value directly
// ArrayList would be more preferable when order is important and access by index is needed
// Keys must be unique because each key identifies a specific value in the HashMap