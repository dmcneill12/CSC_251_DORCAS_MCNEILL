//@Author: Dorcas McNeill
//@Date: 11/1/2026
//@Purpose: Tests Vehicle class functionality
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class VehicleTest {
 //Test Vehicle Constructor
    @Test
    public void testVehicleCreated() {
        //Sample Vehicle
        Vehicle vehicle = new Vehicle("V001", "VIN123", "Toyota", "Camry", 2020, 10000, "Available");

        //Verify vehicle attributes
        assertEquals("V001", vehicle.getVehicleID());
        assertEquals("VIN123", vehicle.getVin());
        assertEquals("Toyota", vehicle.getMake());
        assertEquals("Camry", vehicle.getModel());
        assertEquals(2020, vehicle.getYear());
        assertEquals(10000, vehicle.getMileage());
        assertEquals("Available", vehicle.getStatus());
    }

    //Test Valid/invalid mileage updates
    @Test
    public void testMileageUpdate() {
        Vehicle vehicle = new Vehicle("V001", "VIN123", "Toyota", "Corolla", 2023, 45000, "Available");

        //Increase Successful
        assertTrue(vehicle.updateMileage(47000));
        assertEquals(47000, vehicle.getMileage());

        //Mileage shouldn't decrease
        assertFalse(vehicle.updateMileage(40000));
        assertEquals(47000, vehicle.getMileage());

   
    }
    
}
