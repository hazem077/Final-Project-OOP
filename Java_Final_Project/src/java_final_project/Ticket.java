package java_final_project;


public class Ticket {
    private String ticketNumber;
    private String seatNumber;
    private double price;
    private String classType;
    private Passenger passenger; 
    private Flight flight;

    public Ticket(String ticketNumber, String seatNumber, double price, String classType, Passenger passenger, Flight flight) {
        this.ticketNumber = ticketNumber;
        this.seatNumber = seatNumber;
        setPrice(price);
        setClassType(classType);
        this.passenger = passenger;
        this.flight = flight;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price>0)
        this.price = price;
        else{
            System.out.println("Invalid price");
            this.price=0;
        }
            
    }

    public String getClassType() {
        return classType;
    }

    public void setClassType(String classType) {
        if (classType.equalsIgnoreCase("Business")||classType.equalsIgnoreCase("Economy")) {
            this.classType = classType;
        } else {
            System.out.println("Invalid class type!");
            this.classType = "Economy";
        }
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
    
}
