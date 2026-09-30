package com.labs;

//@Author: Dorcas McNeill
//@Date: 9/28/2026
//@Purpose: This class stores book information 

public class Book {
    //Store info for each book 
    int bookID;
    String title;
    int totalQuantitySold;
    double price;
    double totalRevenue;


    //Create book object 
    public Book(int bookID, String title, int totalQuantitySold, double price, double totalRevenue) {
        this.bookID = bookID;
        this.title = title;
        this.totalQuantitySold = totalQuantitySold;
        this.price = price;
        this.totalRevenue = totalQuantitySold * price;
    }


    //Add another qty to the total qty sold and update revenue
    public void aggregateQty(int quantity) {
        this.totalQuantitySold += quantity;
        this.totalRevenue += quantity * this.price;
    }

    public String toString(){
        return "Book ID: " + bookID + ", Title: " + title + ", Total Quantity Sold: " + totalQuantitySold + ", Price: " + price + ", Total Revenue: " + totalRevenue;
    }

    //Open csv file
    public void openCSVFile(String fileName) {
       //Open sales.csv and process its contents
       System.out.println("Opening CSV file: " + fileName);
       // Process the contents of the CSV file here
       
    

    }
}
