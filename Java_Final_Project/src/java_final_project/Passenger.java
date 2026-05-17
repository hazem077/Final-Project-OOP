package java_final_project;


public class Passenger extends Person{
    private int passportNumber;

    public Passenger(int passportNumber, String first_name, String last_name, String nationality, int national_id, int year_of_birth) {
        super(first_name, last_name, nationality, national_id, year_of_birth);
        this.passportNumber = passportNumber;
    }

    public int getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(int passportNumber) {
        this.passportNumber = passportNumber;
    }

    @Override
    public String toString() {
        return "Passenger{" + "passportNumber=" + passportNumber + '}';
    }
    
    
    
}
