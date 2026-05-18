import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GateDAO {
    
    public static boolean addGate(String gateNumber, String terminal, boolean isAvailable) {
        String sql = "INSERT INTO gates(gate_number, terminal, is_available) VALUES(?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, gateNumber);
            pstmt.setString(2, terminal);
            pstmt.setInt(3, isAvailable ? 1 : 0);
            
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error adding gate: " + e.getMessage());
            return false;
        }
    }
    
    public static List<String> getAllGates() {
        List<String> gates = new ArrayList<>();
        String sql = "SELECT * FROM gates";
        
        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String available = rs.getInt("is_available") == 1 ? "Available" : "Not Available";
                String gate = rs.getInt("gate_id") + "|" + rs.getString("gate_number") + "|" + rs.getString("terminal") + "|" + available;
                gates.add(gate);
            }
            
        } catch (SQLException e) {
            System.out.println("Error retrieving gates: " + e.getMessage());
        }
        
        return gates;
    }
    
    public static boolean updateGateAvailability(String gateNumber, boolean isAvailable) {
        String sql = "UPDATE gates SET is_available = ? WHERE gate_number = ?";
        
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, isAvailable ? 1 : 0);
            pstmt.setString(2, gateNumber);
            pstmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error updating gate: " + e.getMessage());
            return false;
        }
    }
}
