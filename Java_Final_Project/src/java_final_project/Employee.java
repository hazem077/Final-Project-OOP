/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_final_project;

/**
 *
 * @author Dell
 */
public class Employee extends Person{
    private double salary;
    private int id;

    public Employee(double salary, int id, String first_name, String last_name, String nationality, int national_id, int year_of_birth) {
        super(first_name, last_name, nationality, national_id, year_of_birth);
        setSalary(salary);
        setId(id);
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if(salary>1000)
        this.salary = salary;
        else{
            System.out.println("Invalid salary!");
            this.salary=1000;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if(id>0)
        this.id = id;
        else{
            System.out.println("Invalid id!");
            this.id=0;
        }
    }

    @Override
    public String toString() {
        return "Employee{" + "salary=" + salary + ", id=" + id + '}';
    }
    
    
}
