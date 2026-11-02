//@Author: Dorcas McNeill
//@Date: 10/20/2026
//Purpose:saleservicetest class
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
public class SaleServiceTest {
    //Test 10% discount
    @Test
    public void testCalculateFinalPriceWithDiscount() {
        //Create a Sale object with a price of 100 and a discount rate of 0.1 (10%)
        Sale sale = new Sale("1", "John Doe", "Widget", 100.0, 0.1);
        //Calculate the final price after discount
        double finalPrice = sale.calculateFinalPrice();
        //Assert that the final price is equal to 90.0 (100 - 10% of 100)
        assertEquals(90.0, finalPrice, 0.001);
    }

    //Test with no discount
    @Test
    public void testCalculateFinalPriceWithoutDiscount() {
        //Create a Sale object with a price of 100 and a discount rate of 0.0 (no discount)
        Sale sale = new Sale("2", "Jane Smith", "Gadget", 100.0, 0.0);
        //Calculate the final price after discount
        double finalPrice = sale.calculateFinalPrice();
        //Assert that the final price is equal to 100.0 (no discount applied)
        assertEquals(100.0, finalPrice, 0.001);
    }
    //Test with 100% discount
    @Test
    public void testCalculateFinalPriceWithFullDiscount() {
        //Create a Sale object with a price of 100 and a discount rate of 1.0 (100% discount)
        Sale sale = new Sale("3", "Alice Johnson", "Thingamajig", 100.0, 1.0);
        //Calculate the final price after discount
        double finalPrice = sale.calculateFinalPrice();
        //Assert that the final price is equal to 0.0 (100% discount applied)
        assertEquals(0.0, finalPrice, 0.001);
    }   
    //Test total revenue calculation
    @Test
    public void testCalculateTotalRevenue() {
        //Create an ArrayList of Sale objects with different prices and discount rates
        ArrayList<Sale> sales = new ArrayList<>();
        sales.add(new Sale("1", "John Doe", "Widget", 100.0, 0.1)); // Final price: 90.0
        sales.add(new Sale("2", "Jane Smith", "Gadget", 200.0, 0.2)); // Final price: 160.0
        sales.add(new Sale("3", "Alice Johnson", "Thingamajig", 300.0, 0.3)); // Final price: 210.0

        //Calculate the total revenue by summing the final prices of all sales
        double totalRevenue = sales.stream().mapToDouble(Sale::calculateFinalPrice).sum();

        //Assert that the total revenue is equal to 460.0 (90 + 160 + 210)
        assertEquals(460.0, totalRevenue, 0.001);
    }
    //Test avg sale price calculation
    @Test
    public void testCalculateAverageSalePrice() {
        //Create an ArrayList of Sale objects with different prices and discount rates
        ArrayList<Sale> sales = new ArrayList<>();
        sales.add(new Sale("1", "John Doe", "Widget", 100.0, 0.1)); // Final price: 90.0
        sales.add(new Sale("2", "Jane Smith", "Gadget", 200.0, 0.2)); // Final price: 160.0
        sales.add(new Sale("3", "Alice Johnson", "Thingamajig", 300.0, 0.3)); // Final price: 210.0

        //Calculate the average sale price by summing the final prices and dividing by the number of sales
        double averageSalePrice = sales.stream().mapToDouble(Sale::calculateFinalPrice).average().orElse(0.0);

        //Assert that the average sale price is equal to 153.333 (460 / 3)
        assertEquals(153.333, averageSalePrice, 0.001);
    }
    //Test with empty sales list
    @Test
    public void testCalculateAverageSalePriceWithEmptyList() {
        //Create an empty ArrayList of Sale objects
        ArrayList<Sale> sales = new ArrayList<>();

        //Calculate the average sale price, which should be 0.0 for an empty list
        double averageSalePrice = sales.stream().mapToDouble(Sale::calculateFinalPrice).average().orElse(0.0);

        //Assert that the average sale price is equal to 0.0 for an empty list
        assertEquals(0.0, averageSalePrice, 0.001);
    }
}

