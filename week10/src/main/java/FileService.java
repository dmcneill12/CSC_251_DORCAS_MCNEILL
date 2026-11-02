//@Author: Dorcas McNeill
//@Date: 10/20/2026
//purpose: fileservice class

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.PrintWriter;

public class FileService {
    //location of the sales data file
    private static final String salesPath = "data/sales.txt";

    //Read sales data from the file and return as an ArrayList of Sale objects
    public ArrayList<Sale> loadSales() {
        //Create an ArrayList to store Sale objects
        ArrayList<Sale> sales = new ArrayList<>();

        //Open file and read each line, creating a Sale object for each line and adding it to the ArrayList
        try (BufferedReader br = new BufferedReader(new FileReader(salesPath))) {
            String line;
            while ((line = br.readLine()) != null) {

                //Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }
                //Split line by commas to extract sale information
                String[] saleData = line.split(",");

                //Use for loop to iterate through the saleData array and trim whitespace
                for (int i = 0; i < saleData.length; i++) {
                    saleData[i] = saleData[i].trim();
           
                }
                //Convert price and discount rate to double
                double price = Double.parseDouble(saleData[3]);
                double discountRate = Double.parseDouble(saleData[4]);

                //Create a Sale object using the extracted data and add it to the ArrayList
                Sale sale = new Sale(saleData[0], saleData[1], saleData[2], price, discountRate);

                //Add the Sale object to the ArrayList
                sales.add(sale);
            }
        } catch (IOException e) {
            //Print error message if file cannot be read
            System.out.println("Error reading sales data: " + e.getMessage());
        }
        //Return the ArrayList of Sale objects
        return sales;
}

//Save new sale
public void saveSale(Sale sale) {
    //Open file in append mode and write the new sale data to the file
    try (PrintWriter pw = new PrintWriter(new FileWriter(salesPath, true))) {
        //Write the sale data to the file in CSV format
        pw.println(sale.getSaleId() + "," + sale.getCustomerName() + "," + sale.getProductName() + "," + sale.getPrice() + "," + sale.getDiscountRate());
    } catch (IOException e) {
        //Print error message if file cannot be written to
        System.out.println("Error saving sale data: " + e.getMessage());
    }
}

public boolean deleteSale(String saleId) {
    //Load the sales data from the file
    ArrayList<Sale> salesData = loadSales();

    boolean saleFound = false;
    //Find the sale with the given saleId and remove it from the ArrayList
    for (int i = 0; i < salesData.size(); i++) {
        if (salesData.get(i).getSaleId().equals(saleId)) {
            salesData.remove(i);
            //Set saleFound to true to indicate that the sale was found and removed
            saleFound = true;
            break;
        }
    }
    //return false if the sale was not found
    if (!saleFound) {
        return false;
    }
    //Re-write the updated sales data back to the file
    try (PrintWriter pw = new PrintWriter(new FileWriter(salesPath))) {
        for (Sale sale : salesData) {
            pw.println(sale.getSaleId() + "," + sale.getCustomerName() + "," + sale.getProductName() + "," + sale.getPrice() + "," + sale.getDiscountRate());
        }
    } catch (IOException e) {
        //Print error message if file cannot be written to
        System.out.println("Error writing sales data: " + e.getMessage());
        return false;
    }
    return true;
}
}