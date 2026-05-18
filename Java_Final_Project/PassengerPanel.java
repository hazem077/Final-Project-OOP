import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PassengerPanel extends JPanel {
    private JTable passengerTable;
    private DefaultTableModel tableModel;
    private JTextField firstNameField, lastNameField, passportField, emailField, phoneField;
    
    public PassengerPanel() {
        setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Passenger"));
        
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        passportField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        
        inputPanel.add(new JLabel("First Name:"));
        inputPanel.add(firstNameField);
        inputPanel.add(new JLabel("Last Name:"));
        inputPanel.add(lastNameField);
        inputPanel.add(new JLabel("Passport:"));
        inputPanel.add(passportField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(phoneField);
        
        JButton addButton = new JButton("Add Passenger");
        addButton.addActionListener(e -> addPassenger());
        inputPanel.add(addButton);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshTable());
        inputPanel.add(refreshButton);
        
        JButton deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> deletePassenger());
        inputPanel.add(deleteButton);
        
        add(inputPanel, BorderLayout.NORTH);
        
        tableModel = new DefaultTableModel(new String[]{"ID", "First Name", "Last Name", "Passport"}, 0);
        passengerTable = new JTable(tableModel);
        add(new JScrollPane(passengerTable), BorderLayout.CENTER);
        
        refreshTable();
    }
    
    private void addPassenger() {
        try {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String passport = passportField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            
            if (firstName.isEmpty() || lastName.isEmpty() || passport.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (PassengerDAO.addPassenger(firstName, lastName, passport, email, phone)) {
                JOptionPane.showMessageDialog(this, "Passenger added successfully!");
                clearFields();
                refreshTable();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deletePassenger() {
        int selectedRow = passengerTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a passenger to delete", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String passport = (String) tableModel.getValueAt(selectedRow, 3);
        if (PassengerDAO.deletePassenger(passport)) {
            JOptionPane.showMessageDialog(this, "Passenger deleted successfully!");
            refreshTable();
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<String> passengers = PassengerDAO.getAllPassengers();
        for (String passenger : passengers) {
            String[] parts = passenger.split("\\|");
            tableModel.addRow(parts);
        }
    }
    
    private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        passportField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }
}
