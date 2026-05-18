import javax.swing.*;
import java.awt.*;

public class AirportSystemUI extends JFrame {
    private JTabbedPane tabbedPane;
    
    public AirportSystemUI() {
        setTitle("Airport Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        DatabaseSetup.createTables();
        
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Flights", new FlightPanel());
        tabbedPane.addTab("Passengers", new PassengerPanel());
        tabbedPane.addTab("Tickets", new TicketPanel());
        tabbedPane.addTab("Gates", new GatePanel());
        
        add(tabbedPane);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AirportSystemUI());
    }
}
