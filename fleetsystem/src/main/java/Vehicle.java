//package com.apex;

//@Author: Dorcas McNeill
//@Date: 11/1/2026
//@Purpose: Stores vehicle information & manages mileage updates
public class Vehicle {
    
    //Vehicle identifiers
    private String vehicleID;
    private String vin;

    //Vehicle details
    private String make;
    private String model;
    private int year;

    //Mileage & status
    private int mileage;
    private String status;

    //Create vehicle with initial values
    public Vehicle(String vehicleID, String vin, String make, String model, int year, int mileage, String status) {
        //Initialize attributes
        this.vehicleID = vehicleID;
        this.vin = vin;
        this.make = make;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.status = status;
    }

    //Return vehicle information
    public String getVehicleID() {
        return vehicleID;
    }
    public String getVin() {
        return vin;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getMileage() {
        return mileage;
    }

    public String getStatus() {
        return status;
    }   

    //Update vehicle mileage
    //Mileage updates cannot be less than current mileage
    public boolean updateMileage(int newMileage) {
        if(newMileage < mileage || newMileage < 0 ){
            System.out.println("Invalid Mileage");
            return false;
        }
        mileage = newMileage;
        return true;
    }

    //Check if vehicle is available for use
    public boolean canBeUsed(){
        //Check if vehicle is available
        if( status != null && status.equalsIgnoreCase("Available")){
            return true;
        }
        //Vehicle is not available
        System.out.println("Vehicle is not available for use");
        return false;
    }

    

}
