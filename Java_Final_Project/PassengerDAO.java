import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {
    
    public static boolean addPassenger(String firstName, String lastName, String passportNumber, String email, String phone) {
        String sql = "INSERT INTO passengers(first_name, last_name, passport_number, email, phone) VALUES(?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, firstName);
            pstmt.setString(2, lastName);
            pstmt.setString(3, passportNumber);
            pstmt.setString(4, email);
            pstmt.setString(5, phone);
            
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error adding passenger: " + e.getMessage());
            return false;
        }
    }
    
    public static List<String> getAllPassengers() {
        List<String> passengers = new ArrayList<>();
        String sql = "SELECT * FROM passengers";
        
        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String passenger = rs.getInt("passenger_id") + "|" + rs.getString("first_name") + "|" + rs.getString("last_name") + "|" + rs.getString("passport_number");
                passengers.add(passenger);
            }
            
        } catch (SQLException e) {
            System.out.println("Error retrieving passengers: " + e.getMessage());
        }
        
        return passengers;
    }
    
    public static boolean deletePassenger(String passportNumber) {
        String sql = "DELETE FROM passengers WHERE passport_number = ?";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, passportNumber);
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error deleting passenger: " + e.getMessage());
            return false;
        }
    }
}
