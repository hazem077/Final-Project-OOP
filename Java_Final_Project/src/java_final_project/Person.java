
package java_final_project;

public abstract class Person {
    private String first_name;
    private String middle_name;
    private String last_name;
    private String nationality;
    private int national_id;
    private int year_of_birth;

    public Person(String first_name, String middle_name, String last_name, String nationality, int national_id, int year_of_birth) {
        this.first_name = first_name;
        this.middle_name = middle_name;
        this.last_name = last_name;
        this.nationality = nationality;
        setNational_id(national_id);
        setYear_of_birth(year_of_birth);
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getMiddle_name() {
        return middle_name;
    }

    public void setMiddle_name(String middle_name) {
        this.middle_name = middle_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public int getNational_id() {
        return national_id;
    }

    public void setNational_id(int national_id) {
        if (national_id>0)
        this.national_id = national_id;
        else
            System.out.println("Invalid");
    }

    public int getYear_of_birth() {
        return year_of_birth;
    }

    public void setYear_of_birth(int year_of_birth) {
        if (year_of_birth>0)
        this.year_of_birth = year_of_birth;
        else
            System.out.println("Invalid");
    }
    
    
    
    
}
