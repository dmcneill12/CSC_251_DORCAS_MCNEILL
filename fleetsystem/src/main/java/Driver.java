//@Author: Dorcas McNeill
//@Date: 11/1/2026
//@Purpose: Represents a driver in the fleet system

public class Driver {
  
    //Driver Identification
    private String driverID;
    private String firstName;
    private String lastName;

    //License Information
    private String licenseNumber;
    private String licenseClass;
    private String licenseExpirationDate;

    //Driver qualifications/availability
    private String qualifications;
    private String driverStatus;

    //Create new driver
    public Driver(String driverID, String firstName, String lastName, String licenseNumber,
                  String licenseClass, String licenseExpirationDate, String qualifications,
                  String driverStatus) {
        this.driverID = driverID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.licenseNumber = licenseNumber;
        this.licenseClass = licenseClass;
        this.licenseExpirationDate = licenseExpirationDate;
        this.qualifications = qualifications;
        this.driverStatus = driverStatus;
    }

    //Return Driver Information
    public String getDriverID() {
        return driverID;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public String getLicenseClass() {
        return licenseClass;
    }
    public String getLicenseExpirationDate() {
        return licenseExpirationDate;
    }
    public String getQualifications() {
        return qualifications;
    }
    public String getDriverStatus() {
        return driverStatus;
    }


    // Driver qualifications and availability management
    public boolean updateQualifications(String newQualifications) {
     //reject null or empty qualifications
        if (newQualifications == null || newQualifications.trim().isEmpty()) {
            System.out.println("Invalid qualifications");
            return false;
        }
        //Accept valid qualifications
        if(newQualifications.equalsIgnoreCase("Qualified") || 
           newQualifications.equalsIgnoreCase("Unqualified")) {
            this.qualifications = newQualifications;
            return true;
        }
        return false;
    }


    //Update Driver Information
    public boolean updateDriverStatus(String newDriverStatus) {
        //Check if the new driver status is valid
       if (newDriverStatus == null){
        System.out.println("Invalid Driver Status");
        return false;
       }

       //Chack if status is one of the valid options
       if (newDriverStatus.equalsIgnoreCase("Available") ||
           newDriverStatus.equalsIgnoreCase("Unavailable") || 
           newDriverStatus.equalsIgnoreCase("OnTrip")|| 
           newDriverStatus.equalsIgnoreCase("Inactive")
        ) {
           this.driverStatus = newDriverStatus;
           return true;
       }

       //Reject invalid status
       System.out.println("Invalid Driver Status");
       return false;
    }

    //Check if driver is available and qualified for trip
    public boolean canBeAssigned(){
        //Check if driver is available 
        if (this.driverStatus.equalsIgnoreCase("Available") && 
            this.qualifications.equalsIgnoreCase("Qualified")) {
            return true;
        }
        //Reject if driver is not available or qualified
      System.out.println("Driver is not available or qualified for trip");

        return false;
    }

}
