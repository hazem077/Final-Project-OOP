/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_final_project;

/**
 *
 * @author Dell
 */
public class Manger extends Employee{
    private double bonus;

    public Manger(double bonus, double salary, int id, String first_name, String last_name, String nationality, int national_id, int year_of_birth) {
        super(salary, id, first_name, last_name, nationality, national_id, year_of_birth);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bounse) {
        this.bonus = bounse;
    }
    // ميثود المرتبات مع البونص 
public void giveBonus(Employee emp) {
    if ( getBonus()> 0) {
        double newSalary = emp.getSalary() + getBonus();
        emp.setSalary(newSalary);
        System.out.println("Bonus added, New salary for " + emp.getFirst_name() + " is: " + newSalary);
    } else {
        System.out.println("Invalid salary!");
    }
}

    @Override
    public String toString() {
        return "Manger{" + "bonus=" + bonus + '}';
    }
    
    
}
