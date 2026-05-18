import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class FlightPanel extends JPanel {
    private JTable flightTable;
    private DefaultTableModel tableModel;
    private JTextField flightNumberField, departureField, arrivalField, depTimeField, arrTimeField, seatsField;
    private JComboBox<String> statusCombo;
    
    public FlightPanel() {
        setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Flight"));
        
        flightNumberField = new JTextField();
        departureField = new JTextField();
        arrivalField = new JTextField();
        depTimeField = new JTextField();
        arrTimeField = new JTextField();
        seatsField = new JTextField();
        statusCombo = new JComboBox<>(new String[]{"On Time", "Delayed", "Cancelled", "Boarding"});
        
        inputPanel.add(new JLabel("Flight Number:"));
        inputPanel.add(flightNumberField);
        inputPanel.add(new JLabel("Departure:"));
        inputPanel.add(departureField);
        inputPanel.add(new JLabel("Arrival:"));
        inputPanel.add(arrivalField);
        inputPanel.add(new JLabel("Departure Time:"));
        inputPanel.add(depTimeField);
        inputPanel.add(new JLabel("Arrival Time:"));
        inputPanel.add(arrTimeField);
        inputPanel.add(new JLabel("Total Seats:"));
        inputPanel.add(seatsField);
        inputPanel.add(new JLabel("Status:"));
        inputPanel.add(statusCombo);
        
        JButton addButton = new JButton("Add Flight");
        addButton.addActionListener(e -> addFlight());
        inputPanel.add(addButton);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshTable());
        inputPanel.add(refreshButton);
        
        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deleteFlight());
        inputPanel.add(deleteButton);
        
        add(inputPanel, BorderLayout.NORTH);
        
        tableModel = new DefaultTableModel(new String[]{"ID", "Flight #", "Departure", "Arrival", "Status"}, 0);
        flightTable = new JTable(tableModel);
        add(new JScrollPane(flightTable), BorderLayout.CENTER);
        
        refreshTable();
    }
    
    private void addFlight() {
        try {
            String flightNumber = flightNumberField.getText();
            String departure = departureField.getText();
            String arrival = arrivalField.getText();
            String depTime = depTimeField.getText();
            String arrTime = arrTimeField.getText();
            int seats = Integer.parseInt(seatsField.getText());
            String status = (String) statusCombo.getSelectedItem();
            
            if (flightNumber.isEmpty() || departure.isEmpty() || arrival.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (FlightDAO.addFlight(flightNumber, departure, arrival, depTime, arrTime, status, seats)) {
                JOptionPane.showMessageDialog(this, "Flight added successfully!");
                clearFields();
                refreshTable();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteFlight() {
        int selectedRow = flightTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a flight to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String flightNumber = (String) tableModel.getValueAt(selectedRow, 1);
        if (FlightDAO.deleteFlight(flightNumber)) {
            JOptionPane.showMessageDialog(this, "Flight deleted successfully!");
            refreshTable();
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<String> flights = FlightDAO.getAllFlights();
        for (String flight : flights) {
            String[] parts = flight.split("\\|");
            tableModel.addRow(parts);
        }
    }
    
    private void clearFields() {
        flightNumberField.setText("");
        departureField.setText("");
        arrivalField.setText("");
        depTimeField.setText("");
        arrTimeField.setText("");
        seatsField.setText("");
    }
}
