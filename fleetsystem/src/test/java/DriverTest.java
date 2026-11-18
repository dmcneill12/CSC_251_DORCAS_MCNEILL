//@Author Dorcas McNeill
//@Date 11/1/2026
//@Purpose: Test class for the Driver class


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class DriverTest {
    
//Test driver who is initially available
    @Test
    public void testDriverCreation() {
        Driver driver = new Driver("D001", "John", "Doe", "L123456", "Class A", "2025-12-31", "Qualified", "Available");
        
        //Verify that the driver information is correctly set
        assertEquals("D001", driver.getDriverID());
        assertEquals("John", driver.getFirstName());
        assertEquals("Doe", driver.getLastName());
        assertEquals("L123456", driver.getLicenseNumber());
        assertEquals("Class A", driver.getLicenseClass());
        assertEquals("2025-12-31", driver.getLicenseExpirationDate());
        assertEquals("Qualified", driver.getQualifications());
        assertEquals("Available", driver.getDriverStatus());
    }
        //Test driver status update
        //Test driver who is initially available
    @Test
    public void testDriverStatusUpdate() {

        //Create a driver who is initially available
        Driver driver = new Driver("D002", "Jane", "Smith", "L654321", "Class B", "2026-06-30", "Qualified", "Available");
        //Change driver status to on trip
        assertTrue(driver.updateDriverStatus("OnTrip"));
        //Verify that the driver status has been updated
        assertEquals("OnTrip", driver.getDriverStatus());

       

    }

     //Test invalid driver status update
    @Test
    public void testInvalidDriverStatusUpdate() {
        //Create a driver who is initially available
        Driver driver = new Driver("D003", "Alice", "Johnson", "L987654", "Class C", "2024-09-15", "Qualified", "Available");
        //Attempt to change driver status to an invalid status
        assertFalse(driver.updateDriverStatus("InvalidStatus"));
        //Verify that the driver status has not been updated
        assertEquals("Available", driver.getDriverStatus());
    }

}
