import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {
    
    public static void createTables() {
        String[] createTableStatements = {
            "CREATE TABLE IF NOT EXISTS flights (" +
            "flight_id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "flight_number TEXT UNIQUE NOT NULL," +
            "departure_city TEXT NOT NULL," +
            "arrival_city TEXT NOT NULL," +
            "departure_time TEXT NOT NULL," +
            "arrival_time TEXT NOT NULL," +
            "status TEXT NOT NULL," +
            "total_seats INTEGER NOT NULL" +
            ")",
            
            "CREATE TABLE IF NOT EXISTS passengers (" +
            "passenger_id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "first_name TEXT NOT NULL," +
            "last_name TEXT NOT NULL," +
            "passport_number TEXT UNIQUE NOT NULL," +
            "email TEXT NOT NULL," +
            "phone TEXT NOT NULL" +
            ")",
            
            "CREATE TABLE IF NOT EXISTS tickets (" +
            "ticket_id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "flight_id INTEGER NOT NULL," +
            "passenger_id INTEGER NOT NULL," +
            "seat_number TEXT NOT NULL," +
            "booking_date TEXT NOT NULL," +
            "price REAL NOT NULL," +
            "status TEXT NOT NULL," +
            "FOREIGN KEY (flight_id) REFERENCES flights(flight_id)," +
            "FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id)" +
            ")",
            
            "CREATE TABLE IF NOT EXISTS gates (" +
            "gate_id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "gate_number TEXT UNIQUE NOT NULL," +
            "terminal TEXT NOT NULL," +
            "is_available INTEGER NOT NULL" +
            ")",
            
            "CREATE TABLE IF NOT EXISTS flight_gate_assignment (" +
            "assignment_id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "flight_id INTEGER NOT NULL," +
            "gate_id INTEGER NOT NULL," +
            "assignment_time TEXT NOT NULL," +
            "FOREIGN KEY (flight_id) REFERENCES flights(flight_id)," +
            "FOREIGN KEY (gate_id) REFERENCES gates(gate_id)" +
            ")"
        };
        
        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement()) {
            
            for (String sql : createTableStatements) {
                stmt.execute(sql);
            }
            System.out.println("All tables created successfully!");
            
        } catch (SQLException e) {
            System.out.println("Error creating tables: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        createTables();
    }
}
