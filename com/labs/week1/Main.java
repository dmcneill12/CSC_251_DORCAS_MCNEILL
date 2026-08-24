package com.labs.week1;
//@Author: Dorcas McNeill
//@Date: 8/19/2026
//@Pupose: This is the main class that runs the managment system by creating CourseManager object, displaying menu, and handling user input. 
import java.util.Scanner; //Allows us to use Scanner to receive user input
import java.util.InputMismatchException; //Allows us to handle invalid input from user

public class Main {
    

    //Entry point to the program
    public static void main(String[] args){

        //Create CourseManager object to manage students
        CourseManager courseManager = new CourseManager();

        //Receive input using Scanner object
        Scanner inputScanner = new Scanner(System.in);

        //ID numbers for first 10 students
        int[] studentIDs ={
            2100, 2200, 2300, 2400, 2500, 2600, 2700, 2800, 2900, 2109
        };

        //Names for first 10 students
        String[] studentNames ={
            "Dorcas McNeill", "John Kane", "Amber Smith", "Alice Jones", "Sara Brown", "Emily Davis", "Eve Wilson", "Frank Thomas", "Grace Lee", "Daniel Taylor"
        };

        //Storing majors for the first 10 students
        String[] studentMajors ={
            "Computer Science", "Cybersecurity", "Physics", "Psychology", "Biology", "Engineering", "Economics", "History", "Political Science", "Business"
        };

        //Iterate through arrays to create Student objects
        for (int i = 0; i < studentIDs.length; i++){

            //Create object using current array index values for id, name, and major
            Student student = new Student(studentIDs[i], studentNames[i], studentMajors[i]);

            //Add created Student object's to CourseManager
            courseManager.addStudent(student);
        }


        //Displaying all students that are currently stored in CourseManager
        System.out.println("\nAll Students currently enrolled: ");
        courseManager.displayAllStudents();

        //Storing user's menu option
        int userChoice = 0;

        //Repeat menu until Exit option (4) is chosen
        while (userChoice !=4){

            //Displaying menu options
            System.out.println("\nMenu Options:");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student by ID");
            System.out.println("3. View All Students");
            System.out.println("4. Exit"); 

            //Prompt user to select a menu option
            System.out.print("Enter your menu choice (1-4): ");

            try{
                //Read input as an integer
                userChoice = inputScanner.nextInt();

                //Move to next line after reading input
                inputScanner.nextLine();

            } catch (InputMismatchException e){

                //Display error when input is not an integer
                System.out.println("Invalid input. Please enter a number between 1 and 4.");

                //Clearing invalid input from scanner
                inputScanner.nextLine();
                
                //Continue program and return to menu
                continue;

            }
         
            //Manages user's menu choice
            switch (userChoice){
                case 1:
                    //Add Student 
                    System.out.print("Enter Student ID: ");
                    int id;
                    try {
                        //Read input as int
                        id = inputScanner.nextInt();

                        //Move to next line
                        inputScanner.nextLine();

                    } catch (InputMismatchException e) {
                        //Display error when input is not an integer
                        System.out.println("Invalid ID. Please enter a valid Student ID Number.");
                        
                        //Clearing invalid input from scanner
                        inputScanner.nextLine();
                        
                        //Continue program and return to menu
                        continue;
                    }
            

                    System.out.print("Enter Student Name: ");
                    String name = inputScanner.nextLine();

                    System.out.print("Enter Student Major: ");
                    String major = inputScanner.nextLine();

                    //Create new Student object using user input
                    Student newStudent = new Student(id, name, major);

                    //Add new Student object to manager
                    courseManager.addStudent(newStudent);
                    System.out.println("Student successfully added.");
                    break;

                case 2:
                    //Search Student by ID 
                    System.out.print("Enter Student ID to search: ");
                    int searchId;
                    try {
                        //Read input as int
                        searchId = inputScanner.nextInt();

                        //Move to next line
                        inputScanner.nextLine();

                    } catch (InputMismatchException e) {
                        //Display error when input is not an integer
                        System.out.println("Invalid ID. Please enter a valid Student ID.");
                        
                        //Clearing invalid input from scanner
                        inputScanner.nextLine();
                        
                        //Continue program and return to menu
                        continue;
                    }

                    //Search for entered ID num
                    Student foundStudent = courseManager.findStudentById(searchId);

                    //Check if ID was found
                    if (foundStudent != null){
                        System.out.println("Student was found: " + foundStudent.getInfo());
                    } else {
                        System.out.println("Student was not found.");
                    }
                    break;

                case 3:
                    //Display All Students 
                    courseManager.displayAllStudents();
                    break;

                case 4:
                    //Exit option
                    System.out.println("Exiting program.");
                    break;

                default:
                    //Invalid option handling
                    System.out.println("Invalid selection. Please enter a number between 1 and 4.");

            }
        

        }
        inputScanner.close(); //Close scanner when program is finished.





    
}





}