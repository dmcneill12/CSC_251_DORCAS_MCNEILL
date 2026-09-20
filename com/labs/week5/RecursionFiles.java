package com.labs.week5;

//@Author: Dorcas McNeill
//@Date: 9/14/2026
//@Purpose: Implement own recursive code to print file directory structure

// javac -d bin com/labs/week5/RecursionFiles.java
// java -cp bin com.labs.week5.RecursionFiles

import java.io.File; //Allows program to access directories and files
public class RecursionFiles {

    public static void main(String[] args){


        //Create file to represent directory
        File directoryFolder = new File("."); //Represents current directory
System.out.println(directoryFolder.getAbsolutePath());
        printDirectory(directoryFolder, 0);
    }

    public static void printDirectory(File files, int folderLevel){

        //Skip unnecessary files
        if(files.getName().equals(".git") || files.getName().equals(".vscode") || files.getName().equals("bin")){
            return;
        }

       //Indent folders
       for(int i = 0; i < folderLevel; i++){
           System.out.print("    ");
       }
       //Print file and folder names
       System.out.println(files.getName());

       if(!files.isDirectory()){ // Base case: If file is not a directory, return
           return;
       }
       //Get list of files
       File[] filesList = files.listFiles();

       //Recursive case: Loop through files and call printDirectory for each file
       if (filesList != null){
              for(File file : filesList){
                printDirectory(file, folderLevel + 1); // Increment folderLevel for indentation
              }
       }
    }


}