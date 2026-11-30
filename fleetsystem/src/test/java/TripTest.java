//@Author: Dorcas McNeill
//@Date: 11/1/2026
//@Purpose: This class is used to test the Trip class.

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TripTest {

    //Test Trip Creation
    @Test
    public void testTripCreation() {
        //Create vehicle for new trip 
        Vehicle vehicle = new Vehicle("V001", "VIN123", "Toyota", "Camry", 2020, 10000, "Available");

        //Create driver for new trip
        Driver driver = new Driver("D001", "John","Daniels","L123456", "Class A", "2025-12-31", "Qualified", "Available");

        //Create new trip with vehicle and driver
        Trip trip = new Trip("T001", vehicle, driver, "2026-01-01", "2026-01-02", "Scheduled");

        //Verify Trip informatiion is correct 
        assertEquals("T001", trip.getTripID());
        assertEquals(vehicle, trip.getVehicle());
        assertEquals(driver, trip.getDriver());
        assertEquals("2026-01-01", trip.getDepartDate());
        assertEquals("2026-01-02", trip.getArrivalDate());
        assertEquals("Scheduled", trip.getTripStatus());
     }

     //Test Trip Status Update
    @Test
    public void testTripStatusUpdate() {
        //Create vehicle for new trip 
        Vehicle vehicle = new Vehicle("V002", "VIN456", "Ford", "Transit", 2021, 5000, "Available");

        //Create driver for new trip
        Driver driver = new Driver("D002", "Jane","Smith","L654321", "Class B", "2026-06-30", "Qualified", "Available");

        //Create new trip with vehicle and driver
        Trip trip = new Trip("T002", vehicle, driver, "2026-02-01", "2026-02-02", "Scheduled");

        //Change trip status to InProgress
        assertTrue(trip.updateTripStatus("InProgress"));
        //Verify that the trip status has been updated
        assertEquals("InProgress", trip.getTripStatus());
    }

    //Test Invalid Trip Status Update
    @Test
    public void testInvalidTripStatusUpdate() {
        //Create vehicle for new trip 
        Vehicle vehicle = new Vehicle("V003", "VIN789", "Ford", "Transit", 2022, 2000, "Available");

        //Create driver for new trip
        Driver driver = new Driver("D003", "Alice","Johnson","L987654", "Class C", "2024-09-15", "Qualified", "Available");

        //Create new trip with vehicle and driver
        Trip trip = new Trip("T003", vehicle, driver, "2026-03-01", "2026-03-02", "Scheduled");

        //Attempt to change trip status to an invalid status
        assertFalse(trip.updateTripStatus("Pending"));
        //Verify that the trip status has not been updated
        assertEquals("Scheduled", trip.getTripStatus());
    }

    //Test if trip can be scheduled based on vehicle and driver availability
    @Test
    public void testTripScheduling() {
        //Create vehicle for new trip 
        Vehicle vehicle = new Vehicle("V004", "VIN321", "Chevrolet", "Express", 2023, 3000, "Available");

        //Create driver for new trip
        Driver driver = new Driver("D004", "Bob","Williams","L456789", "Class D", "2025-03-20", "Qualified", "Available");

        //Create new trip with vehicle and driver
        Trip trip = new Trip("T004", vehicle, driver, "2026-04-01", "2026-04-02", "Scheduled");

        //Verify that the trip can be scheduled based on vehicle and driver availability
        assertTrue(trip.canBeScheduled());

        //Change driver qualification status to "Unqualified" and verify that the trip cannot be scheduled
        driver.updateQualifications("Unqualified");
        assertFalse(trip.canBeScheduled());
    }

    //Test trip scheduling with maintenance vehicle
    @Test
    public void testTripSchedulingWithMaintenanceVehicle() {
        //Create vehicle for new trip with status "In Maintenance"
        Vehicle vehicle = new Vehicle("V005", "VIN654", "Honda", "Civic", 2024, 1500, "In Maintenance");

        //Create driver for new trip
        Driver driver = new Driver("D005", "Charlie","Brown","L321654", "Class E", "2025-05-10", "Qualified", "Available");


        //Create new trip with vehicle and driver
        Trip trip = new Trip("T005", vehicle, driver, "2026-05-01", "2026-05-02", "Scheduled");

        //Verify that the trip cannot be scheduled due to vehicle maintenance status
        assertFalse(trip.canBeScheduled());
    }


}
