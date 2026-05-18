import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {
    
    public static boolean addFlight(String flightNumber, String departure, String arrival, String departureTime, String arrivalTime, String status, int totalSeats) {
        String sql = "INSERT INTO flights(flight_number, departure_city, arrival_city, departure_time, arrival_time, status, total_seats) VALUES(?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, flightNumber);
            pstmt.setString(2, departure);
            pstmt.setString(3, arrival);
            pstmt.setString(4, departureTime);
            pstmt.setString(5, arrivalTime);
            pstmt.setString(6, status);
            pstmt.setInt(7, totalSeats);
            
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error adding flight: " + e.getMessage());
            return false;
        }
    }
    
    public static List<String> getAllFlights() {
        List<String> flights = new ArrayList<>();
        String sql = "SELECT * FROM flights";
        
        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String flight = rs.getInt("flight_id") + "|" + rs.getString("flight_number") + "|" + rs.getString("departure_city") + "|" + rs.getString("arrival_city") + "|" + rs.getString("status");
                flights.add(flight);
            }
            
        } catch (SQLException e) {
            System.out.println("Error retrieving flights: " + e.getMessage());
        }
        
        return flights;
    }
    
    public static boolean updateFlightStatus(String flightNumber, String newStatus) {
        String sql = "UPDATE flights SET status = ? WHERE flight_number = ?";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newStatus);
            pstmt.setString(2, flightNumber);
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error updating flight: " + e.getMessage());
            return false;
        }
    }
    
    public static boolean deleteFlight(String flightNumber) {
        String sql = "DELETE FROM flights WHERE flight_number = ?";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, flightNumber);
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error deleting flight: " + e.getMessage());
            return false;
        }
    }
}
