package java_final_project;

import java.util.ArrayList;

public class Airport {
    private String airportName;
    private ArrayList<Employee> employeesList;
    private ArrayList<Flight> flightsList;
    private ArrayList<Plane> planesList;

    public Airport(String airportName) {
        this.airportName = airportName;
        this.employeesList = new ArrayList<>();
        this.flightsList = new ArrayList<>();
        this.planesList = new ArrayList<>();
    }
    // اضافه موظفين
    public void addEmployee(Employee emp) {
        employeesList.add(emp);
        System.out.println("Employee " + emp.getFirst_name() + " added to airport database.");
        
    }
    // اضافه طيارات
    public void addPlane(Plane plane) {
        planesList.add(plane);
        System.out.println("Plane " + plane.getModel() + " added to fleet.");
    }
    // اضافه رحلات
    public void addFlight(Flight flight) {
        flightsList.add(flight);
        System.out.println("Flight " + flight.getFlightNumber() + " scheduled successfully.");
    }

    public ArrayList<Employee> getEmployeesList() {
        return employeesList;
    }

    public ArrayList<Flight> getFlightsList() {
        return flightsList;
    }

    public ArrayList<Plane> getPlanesList() {
        return planesList;
    }

    @Override
    public String toString() {
        return "Airport{" + "airportName=" + airportName + ", employeesList=" + employeesList + ", flightsList=" + flightsList + ", planesList=" + planesList + '}';
    }
    
    
    
}
