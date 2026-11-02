//@Author: Dorcas McNeill
//@Date: 10/20/2026
//Purpose:
public class Sale {
    //Store Sale information
    private String saleId;
    private String customerName;
    private String productName;
    private double price;
    private double discountRate;

    //Constructor to initialize Sale object
    public Sale(String saleId, String customerName, String productName, double price, double discountRate) {
        this.saleId = saleId;
        this.customerName = customerName;
        this.productName = productName;
        this.price = price;
        this.discountRate = discountRate;
    }
    //Return sale ID
    public String getSaleId() {
        return saleId;
    }
    //Return customer name
    public String getCustomerName() {
        return customerName;
    }
    //Return product name
    public String getProductName() {
        return productName;
    }
    //Return price
    public double getPrice() {
        return price;
    }
    //Return discount rate
    public double getDiscountRate() {
        return discountRate;
    }
    //Calculate final price after discount
    public double calculateFinalPrice() {
        return price - (price * discountRate);
    }
}
