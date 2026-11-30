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
        Vehicle vehicle = new Vehicle("V001", "VIN123", "Ford", "Transit", 2020, 10000, "Available");

        //Verify vehicle attributes
        assertEquals("V001", vehicle.getVehicleID());
        assertEquals("VIN123", vehicle.getVin());
        assertEquals("Ford", vehicle.getMake());
        assertEquals("Transit", vehicle.getModel());
        assertEquals(2020, vehicle.getYear());
        assertEquals(10000, vehicle.getMileage());
        assertEquals("Available", vehicle.getStatus());
    }

    //Test Valid/invalid mileage updates
    @Test
    public void testMileageUpdate() {
        Vehicle vehicle = new Vehicle("V001", "VIN123", "Ford", "Transit", 2023, 45000, "Available");

        //Increase Successful
        assertTrue(vehicle.updateMileage(47000));
        assertEquals(47000, vehicle.getMileage());

        //Mileage shouldn't decrease
        assertFalse(vehicle.updateMileage(40000));
        assertEquals(47000, vehicle.getMileage());
    }

    //Check if vehicle is available for use
    @Test
    public void testVehicleAvailability() {
        Vehicle vehicle = new Vehicle("V001", "VIN123", "Ford", "Transit", 2023, 45000, "Available");
       //Verify availability based on status
        assertTrue(vehicle.canBeUsed()); 

        //Create vehicle with status "In Maintenance"
        Vehicle vehicle2 = new Vehicle("V002", "VIN456", "Chevrolet", "Express", 2022, 30000, "In Maintenance");

        //Verify vehicle cannot be used
        assertFalse(vehicle2.canBeUsed());
    }

    
}
