/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_final_project;

/**
 *
 * @author Dell
 */
public class Plane  {
    private String model;
    private int numberOfSeats;

    public Plane(String model, int numberOfSeats) {
        this.model = model;
        setNumberOfSeats(numberOfSeats);
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public String toString() {
        return "Plane Model: " + model +  " seats | Status: " +numberOfSeats;
    }
    
    }
    
    
    
    

