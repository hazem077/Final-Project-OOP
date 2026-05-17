
package java_final_project;


public class Hostess extends Employee{
    private int rating;

    public Hostess(int rating, double salary, int id, String first_name, String last_name, String nationality, int national_id, int year_of_birth) {
        super(salary, id, first_name, last_name, nationality, national_id, year_of_birth);
        setRating(rating);
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating>0&&rating<5)
        this.rating = rating;
        else 
            System.out.println("Invalid rating!");
        
    }
    @Override
    public String toString() {
        return "Hostess: " + getFirst_name() +  " | Rating: " + rating + "★";
    }
}

    
   
    
    
    

