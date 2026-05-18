import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class TicketPanel extends JPanel {
    private JTable ticketTable;
    private DefaultTableModel tableModel;
    private JSpinner flightIdSpinner, passengerIdSpinner;
    private JTextField seatField, priceField;
    private JComboBox<String> statusCombo;
    
    public TicketPanel() {
        setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Book Ticket"));
        
        flightIdSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        passengerIdSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10000, 1));
        seatField = new JTextField();
        priceField = new JTextField();
        statusCombo = new JComboBox<>(new String[]{"Booked", "Checked-In", "Cancelled"});
        
        inputPanel.add(new JLabel("Flight ID:"));
        inputPanel.add(flightIdSpinner);
        inputPanel.add(new JLabel("Passenger ID:"));
        inputPanel.add(passengerIdSpinner);
        inputPanel.add(new JLabel("Seat Number:"));
        inputPanel.add(seatField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Status:"));
        inputPanel.add(statusCombo);
        
        JButton bookButton = new JButton("Book Ticket");
        bookButton.addActionListener(e -> bookTicket());
        inputPanel.add(bookButton);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshTable());
        inputPanel.add(refreshButton);
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> cancelTicket());
        inputPanel.add(cancelButton);
        
        add(inputPanel, BorderLayout.NORTH);
        
        tableModel = new DefaultTableModel(new String[]{"ID", "Flight", "Passenger", "Seat", "Price"}, 0);
        ticketTable = new JTable(tableModel);
        add(new JScrollPane(ticketTable), BorderLayout.CENTER);
        
        refreshTable();
    }
    
    private void bookTicket() {
        try {
            int flightId = (Integer) flightIdSpinner.getValue();
            int passengerId = (Integer) passengerIdSpinner.getValue();
            String seat = seatField.getText();
            double price = Double.parseDouble(priceField.getText());
            String status = (String) statusCombo.getSelectedItem();
            String date = LocalDate.now().toString();
            
            if (seat.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (TicketDAO.bookTicket(flightId, passengerId, seat, date, price, status)) {
                JOptionPane.showMessageDialog(this, "Ticket booked successfully!");
                clearFields();
                refreshTable();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void cancelTicket() {
        int selectedRow = ticketTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a ticket to cancel", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int ticketId = Integer.parseInt((String) tableModel.getValueAt(selectedRow, 0));
        if (TicketDAO.cancelTicket(ticketId)) {
            JOptionPane.showMessageDialog(this, "Ticket cancelled successfully!");
            refreshTable();
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<String> tickets = TicketDAO.getAllTickets();
        for (String ticket : tickets) {
            String[] parts = ticket.split("\\|");
            tableModel.addRow(parts);
        }
    }
    
    private void clearFields() {
        flightIdSpinner.setValue(1);
        passengerIdSpinner.setValue(1);
        seatField.setText("");
        priceField.setText("");
    }
}
