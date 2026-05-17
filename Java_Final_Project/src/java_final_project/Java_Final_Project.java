package java_final_project;


public class Java_Final_Project {

  //This is an Airport full system


public class Main {
    public static void main(String[] args) {
        System.out.println("=== STARTING AIRPORT MANAGEMENT SYSTEM ===\n");

        // 1. هنكريت المطار (بيبدأ بـ لستات فاضية وجاهزة زي ما اتفقنا)
        Airport cairoAirport = new Airport("Cairo International Airport");

        // 2. هنكريت طاقم العمل (مدير، طيار، مضيفة)
        Manager mgr = new Manager(5000, 25000, 1, "Hazem", "Ahmed", "Egyptian", 2990101, 1998);
        Pilot pilot = new Pilot("PL-9988", 1200, 20000, 102, "Captain Ahmed", "Ali", "Egyptian", 2850202, 1985);
        Hostess hostess = new Hostess("Arabic, English, Spanish", 5, 12000, 203, "Sarah", "Kamal", "Egyptian", 2950303, 1995);

        // 3. هنضيف الموظفين لداتابيز المطار (Aggregation)
        cairoAirport.addEmployee(mgr);
        cairoAirport.addEmployee(pilot);
        cairoAirport.addEmployee(hostess);
        System.out.println("----------------------------------------------");

        // 4. المدير هيدّي بونص للطيار والمضيفة (Object Interaction)
        System.out.println("[Manager Action]");
        mgr.giveBonus(pilot);
        mgr.giveBonus(hostess);
        System.out.println("----------------------------------------------");

        // 5. هنكريت طيارة ونضيفها لأسطول المطار
        Plane boeing = new Plane("Boeing 777", 300);
        cairoAirport.addPlane(boeing);
        System.out.println("----------------------------------------------");

        // 6. هنعمل رحلة جديدة ونربط فيها (الطيارة + الطيار + المضيفة) -> [Association & Composition]
        Flight flight1 = new Flight("MS777", "New York", boeing, pilot, hostess);
        cairoAirport.addFlight(flight1);
        System.out.println("----------------------------------------------");

        // 7. هنكريت راكب ونحجزه على الرحلة
        Passenger passenger = new Passenger("A22334455", "Mohamed", "Hassan", "Egyptian", 2900404, 1990);
        flight1.bookPassenger(passenger); // الرحلة هتتأكد إن في مكان وتضيفه
        System.out.println("----------------------------------------------");

        // 8. هنطبع تذكرة للراكب ده على الرحلة دي
        Ticket ticket = new Ticket("T-1010", "Seat 12A", 15000, "Business", passenger, flight1);
        
        // طبع بوردنج باص شيك جداً
        ticket.displayTicketDetails();
        
        System.out.println("\n----------------------------------------------");
        // 9. نطبع حالة المطار الإجمالية في الآخر
        System.out.println(cairoAirport);
        System.out.println("=== SYSTEM RUN SUCCESSFUL ===");
    }
}