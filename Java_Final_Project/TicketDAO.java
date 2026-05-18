import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    
    public static boolean bookTicket(int flightId, int passengerId, String seatNumber, String bookingDate, double price, String status) {
        String sql = "INSERT INTO tickets(flight_id, passenger_id, seat_number, booking_date, price, status) VALUES(?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, flightId);
            pstmt.setInt(2, passengerId);
            pstmt.setString(3, seatNumber);
            pstmt.setString(4, bookingDate);
            pstmt.setDouble(5, price);
            pstmt.setString(6, status);
            
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error booking ticket: " + e.getMessage());
            return false;
        }
    }
    
    public static List<String> getAllTickets() {
        List<String> tickets = new ArrayList<>();
        String sql = "SELECT * FROM tickets";
        
        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String ticket = rs.getInt("ticket_id") + "|" + rs.getInt("flight_id") + "|" + rs.getInt("passenger_id") + "|" + rs.getString("seat_number") + "|" + rs.getDouble("price");
                tickets.add(ticket);
            }
            
        } catch (SQLException e) {
            System.out.println("Error retrieving tickets: " + e.getMessage());
        }
        
        return tickets;
    }
    
    public static boolean cancelTicket(int ticketId) {
        String sql = "DELETE FROM tickets WHERE ticket_id = ?";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, ticketId);
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error canceling ticket: " + e.getMessage());
            return false;
        }
    }
}
