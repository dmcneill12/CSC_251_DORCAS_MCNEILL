package com.labs;
//@Author: Dorcas McNeill
//@Date: 9/28/2026
//@Purpose: This is the main class for the book lab

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
public class Main {


    //Entry point to program
    public static void main(String[] args) {

        //Create HashMap
        HashMap<Integer, Book> salesMap = new HashMap<>();

        //Open sales.csv file
        try(BufferedReader br = new BufferedReader(new FileReader("sales.csv"))){

            String line;
            //Read each line till end of csv file
            while ((line = br.readLine()) != null) {
                //Split line by commas
                String[] val = line.split(",");

                //Check if line has all expected columns
                if(val.length != 4){
                    continue; // Skip invalid lines without crashing program
                }

                //Parse individual values after splitting line 
                // [0] = bookID, [1] = title, [2] = totalQuantitySold, [3] = price, [4] = totalRevenue
                int bookID = Integer.parseInt(val[0]);
                String title = val[1];
                int totalQuantitySold = Integer.parseInt(val[2]);
                double price = Double.parseDouble(val[3]);
                double totalRevenue = Double.parseDouble(val[4]);

                //Create new object with parsed values
                Book book = new Book(bookID, title, totalQuantitySold, price, totalRevenue);
                salesMap.put(bookID, book);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        
        //Print the contents of the salesMap
        for (Book book : salesMap.values()) {
            System.out.println(book);
        }



    }
}