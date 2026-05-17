package java_final_project;

import java.util.ArrayList;

public class Flight {
    private String flightNumber;
    private Plane plane;       
    private Pilot pilot;       
    private Hostess hostess;
    
    //المقاعد المحجوزه فالرحله دي
    private ArrayList<Passenger> passengersList;

    public Flight(String flightNumber, Plane plane, Pilot pilot, Hostess hostess) {
        this.flightNumber = flightNumber;
        this.plane = plane;
        this.pilot = pilot;
        this.hostess = hostess;
        this.passengersList = new ArrayList<>();
        
    }
    public void bookPassenger(Passenger passenger) {
        if (passengersList.size() < plane.getNumberOfSeats()) {
            passengersList.add(passenger);
            System.out.println("Passenger " + passenger.getFirst_name() + " booked successfully on flight " + flightNumber);
        } else {
            System.out.println("Sorry, Flight " + flightNumber + " is fully booked!");
        }
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public Plane getPlane() {
        return plane;
    }

    public void setPlane(Plane plane) {
        this.plane = plane;
    }

    public Pilot getPilot() {
        return pilot;
    }

    public void setPilot(Pilot pilot) {
        this.pilot = pilot;
    }

    public Hostess getHostess() {
        return hostess;
    }

    public void setHostess(Hostess hostess) {
        this.hostess = hostess;
    }

    public ArrayList<Passenger> getPassengersList() {
        return passengersList;
    }

    public void setPassengersList(ArrayList<Passenger> passengersList) {
        this.passengersList = passengersList;
    }

    @Override
    public String toString() {
        return "Flight{" + "flightNumber=" + flightNumber + ", plane=" + plane + ", pilot=" + pilot + ", hostess=" + hostess + ", passengersList=" + passengersList + '}';
    }
    
    
    
}
