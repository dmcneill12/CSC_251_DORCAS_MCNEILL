package com.labs;

//@Author: Dorcas McNeill
//@Date: 9/28/2026
//@Purpose: This class stores book information 

public class Book {
    //Store info on each book 
    int bookID;
    String title;
    int totalQuantitySold;
    double price;
    double totalRevenue;


    //Create new book object 
    public Book(int bookID, String title, int quantitySold, double price ) {
        this.bookID = bookID;
        this.title = title;
        this.totalQuantitySold = quantitySold; //First transaction is the initial quantity
        this.price = price; //Store price of the book
        this.totalRevenue = quantitySold * price; //calculate the initial revenue
    }


    //Add another transaction to total qty
    public void aggregateQty(int quantity) {
        this.totalQuantitySold += quantity;//Adds to qty count
        this.totalRevenue += quantity * price;//Add new transaction to revenue
    }

    //Return book info as a string
    public String toString(){
        return "Book ID: " + bookID + ", Title: " + title + ", Total Quantity Sold: " + totalQuantitySold + ", Price: " + price + ", Total Revenue: " + totalRevenue;
    }

}
