package com.labs;
//@Author: Dorcas McNeill
//@Date: 9/28/2026
//@Purpose: This is the main class for the book lab

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
public class Main {


    //Entry point to program
    public static void main(String[] args) {

        //Create HashMap
        HashMap<Integer, Book> salesMap = new HashMap<>();

        //Input File
        String inFile = "sales.csv";
        //Invalid lines file
        String logFile = "exception.log";


        ///Read 
        try(BufferedReader br = new BufferedReader(new FileReader(inFile));
            FileWriter fw = new FileWriter(logFile)){

            String line;
            //Read each line till end of csv file
            while ((line = br.readLine()) != null) {
                if(line.trim().isEmpty()){
                    continue; // Skipping empty lines
                }

                //Split line by commas
                String[] val = line.split(","); 

                //Check if line has all expected columns
                if(val.length != 4){
                    fw.write("Invalid format: " + line + "\n");
                    continue; // Skipping invalid lines without crashing program
                }

                try {
                    // Parse individual values after splitting the line.
                    // [0] = bookID, [1] = title, [2] = totalQuantitySold,
                    // [3] = price, 
                    int bookID = Integer.parseInt(val[0]);
                    String title = val[1];
                    int quantitySold = Integer.parseInt(val[2]);
                    double price = Double.parseDouble(val[3]);
                  
                    if(salesMap.containsKey(bookID)){
                        //Check if bookID exists
                       Book existB = salesMap.get(bookID);
                       // Aggregate quantity sold
                       existB.aggregateQty(quantitySold);
                      
                    } else{
                        Book book = new Book(bookID, title, quantitySold, price);
                        salesMap.put(bookID, book);
                    }

                   
                } catch (NumberFormatException e) {
                    fw.write("Invalid line(Parse Error): " + line + "\n");
                    fw.write("Error parsing line: " + line + "\n");
                
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();// Log exception
        }
        
        //Print the contents of the salesMap
        System.out.println("Book Sales Data:");
        for (Book book : salesMap.values()) {
            System.out.println(book);
        }
        

        //Summary Report
        double totalRevAllBooks = 0;
        Book bestSeller = null;
        Book highestQtySold = null;

        for (Book book : salesMap.values()) {
            // Calculate total revenue for all books
            totalRevAllBooks += book.totalRevenue();

            // Find the best-selling book 
            if (bestSeller == null || book.totalRevenue() > bestSeller.totalRevenue()) {
                bestSeller = book;
            }

            // Find the book with the highest quantity sold
            if (highestQtySold == null || book.totalQuantitySold() > highestQtySold.totalQuantitySold()) {
                highestQtySold = book;
            }
        }


        // Print the summary report
        System.out.println("\nSummary Report:");
        System.out.println("Total Revenue Across All Books: $" + totalRevAllBooks);
        System.out.println("Best-Selling Book: " + bestSeller);
        System.out.println("Book with Highest Quantity Sold: " + highestQtySold);



    }
}