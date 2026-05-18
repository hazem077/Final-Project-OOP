import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class GatePanel extends JPanel {
    private JTable gateTable;
    private DefaultTableModel tableModel;
    private JTextField gateNumberField, terminalField;
    private JCheckBox availableCheckBox;
    
    public GatePanel() {
        setLayout(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Gate"));
        
        gateNumberField = new JTextField();
        terminalField = new JTextField();
        availableCheckBox = new JCheckBox("Available", true);
        
        inputPanel.add(new JLabel("Gate Number:"));
        inputPanel.add(gateNumberField);
        inputPanel.add(new JLabel("Terminal:"));
        inputPanel.add(terminalField);
        inputPanel.add(availableCheckBox);
        
        JButton addButton = new JButton("Add Gate");
        addButton.addActionListener(e -> addGate());
        inputPanel.add(addButton);
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshTable());
        inputPanel.add(refreshButton);
        
        JButton updateButton = new JButton("Toggle Status");
        updateButton.addActionListener(e -> toggleGateStatus());
        inputPanel.add(updateButton);
        
        add(inputPanel, BorderLayout.NORTH);
        
        tableModel = new DefaultTableModel(new String[]{"ID", "Gate Number", "Terminal", "Status"}, 0);
        gateTable = new JTable(tableModel);
        add(new JScrollPane(gateTable), BorderLayout.CENTER);
        
        refreshTable();
    }
    
    private void addGate() {
        try {
            String gateNumber = gateNumberField.getText();
            String terminal = terminalField.getText();
            boolean available = availableCheckBox.isSelected();
            
            if (gateNumber.isEmpty() || terminal.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (GateDAO.addGate(gateNumber, terminal, available)) {
                JOptionPane.showMessageDialog(this, "Gate added successfully!");
                clearFields();
                refreshTable();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void toggleGateStatus() {
        int selectedRow = gateTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a gate to update", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String gateNumber = (String) tableModel.getValueAt(selectedRow, 1);
        String currentStatus = (String) tableModel.getValueAt(selectedRow, 3);
        boolean newStatus = !currentStatus.equals("Available");
        
        if (GateDAO.updateGateAvailability(gateNumber, newStatus)) {
            JOptionPane.showMessageDialog(this, "Gate status updated!");
            refreshTable();
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<String> gates = GateDAO.getAllGates();
        for (String gate : gates) {
            String[] parts = gate.split("\\|");
            tableModel.addRow(parts);
        }
    }
    
    private void clearFields() {
        gateNumberField.setText("");
        terminalField.setText("");
        availableCheckBox.setSelected(true);
    }
}
