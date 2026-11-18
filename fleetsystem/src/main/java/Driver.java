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

    //Update Driver Information
    public boolean updateDriverStatus(String newDriverStatus) {
        //Check if the new driver status is valid
       if (newDriverStatus == null){
        System.out.println("Invalid driver Status");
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
       System.out.println("Invalid driver Status");
       return false;
    }
}
