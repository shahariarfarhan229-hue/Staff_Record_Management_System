package ui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Staff;
import service.StaffService;

public class StaffManagementGUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private final StaffService staffService;
    private JTextField txtId, txtName, txtDepartment, txtDesignation, txtSalary, txtSearch;
    private DefaultTableModel tableModel;
    private JTable staffTable;

    public StaffManagementGUI() {
        staffService = new StaffService();
        initComponents();
        refreshTable(staffService.getAllStaff());
    }

    private void initComponents() {
        setTitle("Staff Record Management System");
        setSize(820, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("STAFF RECORD MANAGEMENT SYSTEM", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Staff Details"));
        formPanel.setPreferredSize(new Dimension(280, 0));

        txtId = new JTextField();
        txtName = new JTextField();
        txtDepartment = new JTextField();
        txtDesignation = new JTextField();
        txtSalary = new JTextField();

        formPanel.add(new JLabel("Staff ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(txtName);
        formPanel.add(new JLabel("Department:"));
        formPanel.add(txtDepartment);
        formPanel.add(new JLabel("Designation:"));
        formPanel.add(txtDesignation);
        formPanel.add(new JLabel("Salary:"));
        formPanel.add(txtSalary);

        JButton btnClear = new JButton("Clear Fields");
        btnClear.addActionListener(e -> clearFields());
        formPanel.add(new JLabel());
        formPanel.add(btnClear);

        add(formPanel, BorderLayout.WEST);

        String[] columns = {"ID", "Name", "Department", "Designation", "Salary"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        staffTable = new JTable(tableModel);
        staffTable.getSelectionModel().addListSelectionListener(e -> {
            int row = staffTable.getSelectedRow();
            if (row >= 0) {
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtName.setText(tableModel.getValueAt(row, 1).toString());
                txtDepartment.setText(tableModel.getValueAt(row, 2).toString());
                txtDesignation.setText(tableModel.getValueAt(row, 3).toString());
                txtSalary.setText(tableModel.getValueAt(row, 4).toString());
            }
        });
        add(new JScrollPane(staffTable), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnAdd = new JButton("Add Staff");
        JButton btnUpdate = new JButton("Update Staff");
        JButton btnDelete = new JButton("Delete Staff");
        JButton btnViewAll = new JButton("View All");
        txtSearch = new JTextField(8);
        JButton btnSearch = new JButton("Search by ID");

        btnAdd.addActionListener(e -> addStaffAction());
        btnUpdate.addActionListener(e -> updateStaffAction());
        btnDelete.addActionListener(e -> deleteStaffAction());
        btnViewAll.addActionListener(e -> refreshTable(staffService.getAllStaff()));
        btnSearch.addActionListener(e -> searchStaffAction());

        bottomPanel.add(btnAdd);
        bottomPanel.add(btnUpdate);
        bottomPanel.add(btnDelete);
        bottomPanel.add(btnViewAll);
        bottomPanel.add(new JLabel("ID:"));
        bottomPanel.add(txtSearch);
        bottomPanel.add(btnSearch);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addStaffAction() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String dept = txtDepartment.getText().trim();
            String desig = txtDesignation.getText().trim();
            double salary = Double.parseDouble(txtSalary.getText().trim());

            if (name.isEmpty() || dept.isEmpty() || desig.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            Staff staff = new Staff(id, name, dept, desig, salary);
            if (staffService.addStaff(staff)) {
                JOptionPane.showMessageDialog(this, "Staff record added successfully!");
                clearFields();
                refreshTable(staffService.getAllStaff());
            } else {
                JOptionPane.showMessageDialog(this, "Staff ID already exists!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for ID and Salary.");
        }
    }

    private void updateStaffAction() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String dept = txtDepartment.getText().trim();
            String desig = txtDesignation.getText().trim();
            double salary = Double.parseDouble(txtSalary.getText().trim());

            if (staffService.updateStaff(id, dept, desig, salary)) {
                JOptionPane.showMessageDialog(this, "Record updated successfully!");
                clearFields();
                refreshTable(staffService.getAllStaff());
            } else {
                JOptionPane.showMessageDialog(this, "Staff with ID " + id + " not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for ID and Salary.");
        }
    }

    private void deleteStaffAction() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            if (staffService.deleteStaff(id)) {
                JOptionPane.showMessageDialog(this, "Staff record deleted successfully!");
                clearFields();
                refreshTable(staffService.getAllStaff());
            } else {
                JOptionPane.showMessageDialog(this, "Staff with ID " + id + " not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid Staff ID to delete.");
        }
    }

    private void searchStaffAction() {
        try {
            int id = Integer.parseInt(txtSearch.getText().trim());
            Staff found = staffService.searchStaffById(id);
            if (found != null) {
                tableModel.setRowCount(0);
                tableModel.addRow(new Object[]{
                    found.getId(), found.getName(), found.getDepartment(),
                    found.getDesignation(), String.format("%.2f", found.getSalary())
                });
            } else {
                JOptionPane.showMessageDialog(this, "Staff with ID " + id + " not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid numeric ID to search.");
        }
    }

    private void refreshTable(List<Staff> list) {
        tableModel.setRowCount(0);
        for (Staff s : list) {
            tableModel.addRow(new Object[]{
                s.getId(), s.getName(), s.getDepartment(),
                s.getDesignation(), String.format("%.2f", s.getSalary())
            });
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtDepartment.setText("");
        txtDesignation.setText("");
        txtSalary.setText("");
    }
}
