//@Author: Dorcas McNeill
//@Date: 10/20/2026
//Purpose: saleservice test
import java.util.List;
public class SaleService {
    //Calculate revenue after discounts
    public double calculateRevenue(List<Sale> sales) {
        double totalRevenue = 0.0;
        for (Sale sale : sales) {
            totalRevenue += sale.calculateFinalPrice();
        }
        return totalRevenue;
    }
    //Calculate avg sale after discounts
    public double calculateAverageSale(List<Sale> sales) {
        if (sales.isEmpty()) {
            return 0.0;
        }
        double totalRevenue = calculateRevenue(sales);
        return totalRevenue / sales.size();
    }
}
