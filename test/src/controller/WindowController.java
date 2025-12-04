package controller;

import gui.MainWindow;
import model.Product;
import model.ProductDAO;

import java.awt.event.*;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class WindowController implements ActionListener {
    private final ProductDAO dao;
    private final MainWindow view;
    private final DefaultTableModel model;
    private final TableRowSorter<DefaultTableModel> sorter;

    public WindowController(ProductDAO dao, MainWindow view) {
        this.dao = dao;
        this.view = view;

        // Button listeners
        this.view.btnAdd.addActionListener(this);
        this.view.btnUpdate.addActionListener(this);
        this.view.btnDelete.addActionListener(this);
        this.view.btnClear.addActionListener(this);

        // Table listener
        this.view.table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                fillFields();
            }
        });

        // Search configuration
        model = (DefaultTableModel) view.table.getModel();
        sorter = new TableRowSorter<>(model);
        view.table.setRowSorter(sorter);

        this.view.txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = view.txtSearch.getText();
                if (text.trim().length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
        });

        loadTable();
    }

    public void start() {
        view.setLocationRelativeTo(null);
        view.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == view.btnAdd) add();
        else if (e.getSource() == view.btnUpdate) update();
        else if (e.getSource() == view.btnDelete) delete();
        else if (e.getSource() == view.btnClear) clear();
    }

    // Load products into table
    private void loadTable() {
        List<Product> list = dao.list();
        model.setRowCount(0);
        Object[] ob = new Object[4];
        for (Product p : list) {
            ob[0] = p.id();
            ob[1] = p.name();
            ob[2] = p.price();
            ob[3] = p.quantity();
            model.addRow(ob);
        }
    }

    private void add() {
        if (view.txtName.getText().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Name is required");
            return;
        }
        try {
            Product p = new Product(0,
                view.txtName.getText(),
                Double.parseDouble(view.txtPrice.getText()),
                Integer.parseInt(view.txtQuantity.getText())
            );

            if (dao.register(p)) {
                JOptionPane.showMessageDialog(null, "Product Added");
                loadTable();
                clear();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Error: Price and Quantity must be numbers.");
        }
    }

    private void update() {
        if (view.txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Select a product");
            return;
        }
        try {
            Product p = new Product(
                Integer.parseInt(view.txtId.getText()),
                view.txtName.getText(),
                Double.parseDouble(view.txtPrice.getText()),
                Integer.parseInt(view.txtQuantity.getText())
            );

            if (dao.modify(p)) {
                JOptionPane.showMessageDialog(null, "Product Updated");
                loadTable();
                clear();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Verify numeric data.");
        }
    }

    private void delete() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Select a row");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
            view,
            "Are you sure you want to delete this product?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirmation == JOptionPane.YES_OPTION) {
            int modelRow = view.table.convertRowIndexToModel(row);
            int id = (int) model.getValueAt(modelRow, 0);

            if (dao.delete(id)) {
                JOptionPane.showMessageDialog(null, "Product Deleted");
                loadTable();
                clear();
            }
        }
    }

    // Fill fields when selecting a row
    private void fillFields() {
        int row = view.table.getSelectedRow();
        if (row != -1) {
            int id = (int) view.table.getValueAt(row, 0);
            view.txtId.setText(String.valueOf(id));
            view.txtName.setText(view.table.getValueAt(row, 1).toString());
            view.txtPrice.setText(view.table.getValueAt(row, 2).toString());
            view.txtQuantity.setText(view.table.getValueAt(row, 3).toString());
        }
    }

    private void clear() {
        view.txtId.setText("");
        view.txtName.setText("");
        view.txtPrice.setText("");
        view.txtQuantity.setText("");
        view.txtSearch.setText("");
    }
}