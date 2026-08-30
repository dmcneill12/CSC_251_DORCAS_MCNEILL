package com.labs.week2;
//@Author: Dorcas McNeill
//@Date: 8/24/2026
//@Purpose: Main class to the generics program

import java.util.ArrayList; //Allows program to use ArrayList class

public class Main {
    
// javac -d bin com/labs/week2/*.java
// java -cp bin com.labs.week2.Main

//Entry point of the program    
public static void main(String[] args){

//Creates ArrayList of names that holds String Type
ArrayList<String> namesList = new ArrayList<>();

//Adding student names
namesList.add("Sarah");
namesList.add("Taylor");
namesList.add("Amber");
namesList.add("John");
namesList.add("Michael");

//Testing GenericUtils printList method with string
ArrayList<String> testList = new ArrayList<>();
testList.add("Dog");
testList.add("Cat");
testList.add("Bird");
System.out.println("String List:");
GenericUtils.printList(testList);

//Testing GenericUtils printList method with Integers
ArrayList<Integer> testNums = new ArrayList<>();
testNums.add(8);
testNums.add(16);
testNums.add(24);
System.out.println("Integer List:");
GenericUtils.printList(testNums);

//Getting last item in testList & print result
String lastItem = GenericUtils.getLast(testList);
System.out.println("Last Item In List: " + lastItem);

//Getting last number in testNums & print result
Integer lastNum = GenericUtils.getLast(testNums);
System.out.println("Last Number In List: " + lastNum);

//Convert & store testList into array and print values from array
Object[] testArray =  GenericUtils.setList(testList);
for(Object animal : testArray){
    System.out.println("Test setList with String: " + animal);
}

//Convert & store Int list into array and print 
Object[] numArray = GenericUtils.setList(testNums);
for(Object num : numArray){
    System.out.println("Test setList with Integers: "+ num);
}

//Creates ArrayList of GPA's that holds double type
ArrayList<Double> gpaList = new ArrayList<>();

//Adding student's gpa's
gpaList.add(4.0);
gpaList.add(3.4);
gpaList.add(3.7);
gpaList.add(2.98);
gpaList.add(3.17);

System.out.println("Student Names:");
//Enhanced for loop to print student names
for(String name : namesList){
    System.out.println(name);
}

System.out.println("Student GPA's:");
//Enhanced for loop to print student gpas
for(Double gpa : gpaList){
    System.out.println(gpa);
}
//Generics provide compile-time type safety
//Do not have to manually cast objects to different types
//Without Generics, programs will compile without any errors/warnings and crush at runtime

//Test Generic Class with String
Box<String> boxString = new Box<String>();
boxString.add("Hello World!");//Add String
System.out.println("String Box: " + boxString.get()); //Retrieves and prints string box

boxString.delete();//Remove current item from Box
System.out.println("String box after deleting: " + boxString.get());

//Test Generic class with integer
Box<Integer> boxInt = new Box<>();
boxInt.add(25); //Add int 
System.out.println("Integer Box: " + boxInt.get()); //Retrieves and print int box

//Test Generic class with student object
Box<Student> boxStudent = new Box<>();
boxStudent.add(new Student("Jane", 3.9)); //Add student object 
System.out.println("Student Box:" + boxStudent.get()); //Retrieves and prints student object box

//Test DataManager with string
DataManager<String> stringData = new DataManager<>();
stringData.add("Grapes");
stringData.add("Peaches");
stringData.add("Mangos");

//Print All items in DataManger list
stringData.printAll();

//Retrieve item at index & print result
String fruit = stringData.get(2);
System.out.println("Value At Index 2: " + fruit);

//Retrieve num of items in list & print result
int size = stringData.getSize();
System.out.println("DataManager String List Size: " + size);

//Remove item from list & print updated list
stringData.remove("Peaches");
stringData.printAll();

//Test DataManager with Integers
DataManager<Integer> numData = new DataManager<>();
numData.add(5);
numData.add(10);
numData.add(15);

//Print all Numbers
numData.printAll();

//Retrieve number at index & print result
Integer num = numData.get(0);
System.out.println("Number At Index 0: " + num);

//Retrieve num of items in list & print result
int numSize = numData.getSize();
System.out.println("DataManager Int List Size: " + numSize);

//Remove item from list & print updated list
numData.remove(10);
numData.printAll();

//Test DataManager with Student Object
DataManager<Student> studentData = new DataManager<>();
studentData.add(new Student("Tyler",3.5));
studentData.add(new Student("Heather", 3.2));
studentData.add(new Student("Brad", 3.6));

//Print all students
studentData.printAll();

//Retrieve item at index & print result
Student student = studentData.get(2);
System.out.println("Student At Index 2: " + student);

//Retrieve num of students in list & print result
int studentSize = studentData.getSize();
System.out.println("DataManager Student List Size: " + studentSize);

//Remove student  from list & print updated list
studentData.remove(student); //student variable contains Brad student object
studentData.printAll();

}







}
