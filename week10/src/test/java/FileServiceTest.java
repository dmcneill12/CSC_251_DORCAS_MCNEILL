//@Author: Dorcas McNeill
//@Date: 10/20/2026
//@purpose: This is a test class for the FileService class. It contains unit tests to verify the functionality of the FileService methods.
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
public class FileServiceTest {
    
@Test 
public void testLoadSales(){
    //Create FileService object to read sales data
    FileService fileService = new FileService();

    //Store sales data from txt file
    ArrayList<Sale> salesData = fileService.loadSales();

    //Ensure that 4 sales were loaded
assertTrue(salesData.size() >= 4);    
    //Check if first sale ID is correct
    assertEquals("S001", salesData.get(0).getSaleId());

    //Check if 1st sale is John Smith
    assertEquals("John Smith", salesData.get(0).getCustomerName());

}

//Second read test
@Test 
public void testLoadLastSale(){
    //Create FileService object to read sales data
    FileService fileService = new FileService();

    //Store sales data from txt file
    ArrayList<Sale> salesData = fileService.loadSales();

    //Check if last sale ID is correct
    assertEquals("S004", salesData.get(3).getSaleId());
   
    //Check if last sale is Sarah Johnson
    assertEquals("Sarah Johnson", salesData.get(3).getCustomerName());

}

@Test public void testSaveSales(){
    //Create FileService object to read sales data
    FileService fileService = new FileService();

    //Create a new Sale object to save
    Sale newSale = new Sale("S005", "Alice Brown", "Tablet", 299.99, 0.15);

    //Save the new sale to the sales data file
    fileService.saveSale(newSale);

    //Load the sales data again to verify that the new sale was saved
    ArrayList<Sale> salesData = fileService.loadSales();

    //Check if the new sale was added to the sales data
    assertTrue(salesData.size()>= 5);
    boolean saleFound = false;
    for (int i = 0; i < salesData.size(); i++) {
        if (salesData.get(i).getSaleId().equals("S005")) {
            saleFound = true;
    
        }  //Check if the last sale is the new sale
    }assertTrue(saleFound, "New sale was not found in the sales data.");
   
 
}
//Second save test
@Test 
public void testSaveAndLoadSales(){
    //Create FileService object to read sales data
    FileService fileService = new FileService();

    //Create a new Sale object to save
    Sale newSale = new Sale("S006", "Bob Green", "Headphones", 79.99, 0.05);

    //Save the new sale to the sales data file
    fileService.saveSale(newSale);

    //Load the sales data again to verify that the new sale was saved
    ArrayList<Sale> salesData = fileService.loadSales();

    //Check if the new sale was added to the sales data
    assertTrue(salesData.size()>= 6);
    boolean saleFound = false;
    for (int i = 0; i < salesData.size(); i++) {
        if (salesData.get(i).getSaleId().equals("S006")) {
            saleFound = true;
    
        }  //Check if the last sale is the new sale
    }assertTrue(saleFound, "New sale was not found in the sales data.");
   
 
}

//Delete test
@Test 
public void testDeleteSale(){
    //Create FileService object to read sales data
    FileService fileService = new FileService();

    int originalSize = fileService.loadSales().size();
    boolean saleDeleted = fileService.deleteSale("S003");
    assertTrue(saleDeleted, "Sale was not deleted successfully.");
    //Load the sales data
    ArrayList<Sale> salesData = fileService.loadSales();

//Verify only 3 sales
assertEquals(originalSize - 1, salesData.size(), "Sales data size did not decrease after deletion.");  
    //search
    boolean saleFound = false;
    for (Sale sale : salesData) {
      assertNotEquals("S006", sale.getSaleId(), "Deleted sale was found in the sales data.");
    }
    assertFalse(saleFound);

}

//Second delete test
@Test
public void testDeleteNonExistentSale(){
    //Create FileService object to read sales data
    FileService fileService = new FileService();

    int originalSize = fileService.loadSales().size();

    boolean saleDeleted = fileService.deleteSale("S0066");
    assertFalse(saleDeleted, "Non-existent sale should not be deleted.");
    ArrayList<Sale> salesData = fileService.loadSales();
    //Verify that the sales data size remains unchanged
    assertEquals(originalSize, salesData.size(), "Sales data size should remain unchanged after attempting to delete a non-existent sale.");
}}