/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_final_project;

/**
 *
 * @author Dell
 */
public class Pilot extends Employee{
    private int licenseNumber;
    private int flightHours;

    public Pilot(int licenseNumber, int flightHours, double salary, int id, String first_name, String last_name, String nationality, int national_id, int year_of_birth) {
        super(salary, id, first_name, last_name, nationality, national_id, year_of_birth);
        setLicenseNumber(licenseNumber);
        setFlightHours(flightHours);
    }

    public int getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(int licenseNumber) {
        if (licenseNumber>0)
        this.licenseNumber = licenseNumber;
        
        
    }

    public int getFlightHours() {
        return flightHours;
    }

    public void setFlightHours(int flightHours) {
        if(flightHours>0)
        this.flightHours = flightHours;
        else{
            System.out.println("Invalid flight hours!");
        }
    }

    @Override
    public String toString() {
        return "Pilot{" + "licenseNumber=" + licenseNumber + ", flightHours=" + flightHours + '}';
    }
    
    
}
