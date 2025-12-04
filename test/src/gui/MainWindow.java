package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainWindow extends JFrame {
    public JTextField txtId = new JTextField(10);
    public JTextField txtName = new JTextField(20);
    public JTextField txtPrice = new JTextField(10);
    public JTextField txtQuantity = new JTextField(10);
    public JTextField txtSearch = new JTextField(20); // Search field

    public JButton btnAdd = new JButton("Add");
    public JButton btnUpdate = new JButton("Update");
    public JButton btnDelete = new JButton("Delete");
    public JButton btnClear = new JButton("Clear");

    public DefaultTableModel modelTable = new DefaultTableModel();
    public JTable table = new JTable(modelTable);

    public MainWindow() {
        setTitle("Store Management"); // Window title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setLayout(new BorderLayout());

        // --- Form Panel ---
        JPanel northPanel = new JPanel(new BorderLayout());
        JPanel dataPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        dataPanel.setBorder(BorderFactory.createTitledBorder("Product Data"));

        dataPanel.add(new JLabel("ID:"));
        dataPanel.add(txtId);
        txtId.setEditable(false); 
        dataPanel.add(new JLabel("Name:"));
        dataPanel.add(txtName);
        dataPanel.add(new JLabel("Price:"));
        dataPanel.add(txtPrice);
        dataPanel.add(new JLabel("Quantity:"));
        dataPanel.add(txtQuantity);

        // --- Button Panel ---
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        
        // --- Search Panel ---
        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(txtSearch);

        northPanel.add(dataPanel, BorderLayout.CENTER);
        northPanel.add(buttonPanel, BorderLayout.SOUTH);
        northPanel.add(searchPanel, BorderLayout.NORTH);

        // --- Table ---
        modelTable.addColumn("ID");
        modelTable.addColumn("Name");
        modelTable.addColumn("Price");
        modelTable.addColumn("Quantity");
        JScrollPane scrollTable = new JScrollPane(table);

        add(northPanel, BorderLayout.NORTH);
        add(scrollTable, BorderLayout.CENTER);
    }
    
    /*
    // Main temporal
    public static void main(String[] args) {
        new VentanaPrincipal().setVisible(true);
    }

    */
}