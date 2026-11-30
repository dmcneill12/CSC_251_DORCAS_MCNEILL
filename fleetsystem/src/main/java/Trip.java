//@Author Dorcas McNeill
//@Date 11/1/2026
//@Purpose: Represents a trip in the fleet system


public class Trip {
  //Trip Identification
    private String tripID;

    //Driver and Vehicle Information
    private Vehicle vehicle;
    private Driver driver;
    
   //Departure arrival Information
   private String departDate;
   private String arrivalDate;

   //Trip status
   private String tripStatus;

   //Create new trip
    public Trip(String tripID, Vehicle vehicle, Driver driver, String departDate,
                String arrivalDate, String tripStatus) {
         this.tripID = tripID;
         this.vehicle = vehicle;
         this.driver = driver;
         this.departDate = departDate;
         this.arrivalDate = arrivalDate;
         this.tripStatus = tripStatus;
    }

    //Return Trip Information
    public String getTripID() {
        return tripID;
    }   
    public Vehicle getVehicle() {
        return vehicle;
    }
    public Driver getDriver() {
        return driver;
    }
    public String getDepartDate() {
        return departDate;
    }
    public String getArrivalDate() {
        return arrivalDate;
    }
    public String getTripStatus() {
        return tripStatus;
    }

    //Update Trip Information if new status is valid
    public boolean updateTripStatus(String newTripStatus) {
        //Check if the new trip status is valid
        if (newTripStatus == null){
            System.out.println("Invalid trip Status");
            return false;
        }
        //Check if status is one of the valid options
        if (newTripStatus.equalsIgnoreCase("Scheduled") ||
            newTripStatus.equalsIgnoreCase("InProgress") || 
            newTripStatus.equalsIgnoreCase("Completed")|| 
            newTripStatus.equalsIgnoreCase("Cancelled")) {
            this.tripStatus = newTripStatus;
            return true;
        }
        //Reject invalid status
        System.out.println("Invalid trip Status");
        return false;
    }

    //Check if trip can be scheduled
    public boolean canBeScheduled() {
        //Check if vehicle and driver are available
        if (vehicle != null && driver != null) {
            return vehicle.canBeUsed() && driver.canBeAssigned();
        }
        return false;
    }
}
