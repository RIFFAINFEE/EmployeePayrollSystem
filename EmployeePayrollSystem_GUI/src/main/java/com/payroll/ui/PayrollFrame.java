package com.payroll.ui;

import com.payroll.dao.EmployeeDAO;
import com.payroll.dao.PayrollDAO;
import com.payroll.model.Employee;
import com.payroll.model.Payroll;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PayrollFrame extends JFrame {
    private int empId;
    private String empName;
    private JLabel nameLabel;
    private JTextField allowancesField, deductionsField, netField;
    private EmployeeDAO empDao = new EmployeeDAO();
    private PayrollDAO payrollDao = new PayrollDAO();

    // JTable for runtime display
    private JTable payrollTable;
    private DefaultTableModel payrollModel;

    public PayrollFrame(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
        setTitle("Payroll - " + empName);
        setSize(450, 450);
        setLocationRelativeTo(null);
        init();
    }

    private void init() {
        setLayout(new BorderLayout(10,10));

        // Payroll Table
        String[] columns = {"Allowances", "Deductions", "Net Salary"};
        payrollModel = new DefaultTableModel(columns, 0);
        payrollTable = new JTable(payrollModel);
        JScrollPane scroll = new JScrollPane(payrollTable);
        scroll.setPreferredSize(new Dimension(400,150));
        add(scroll, BorderLayout.NORTH);

        // Main input panel
        JPanel p = new JPanel(new GridLayout(5,2,8,8));
        p.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        p.add(new JLabel("Employee:"));
        nameLabel = new JLabel(empName);
        p.add(nameLabel);

        p.add(new JLabel("Basic Salary:"));
        Employee e = empDao.getById(empId);
        p.add(new JLabel(String.valueOf(e.getBasicSalary())));

        p.add(new JLabel("Allowances:"));
        allowancesField = new JTextField("0");
        p.add(allowancesField);

        p.add(new JLabel("Deductions:"));
        deductionsField = new JTextField("0");
        p.add(deductionsField);

        p.add(new JLabel("Net Salary:"));
        netField = new JTextField();
        netField.setEditable(false);
        p.add(netField);

        add(p, BorderLayout.CENTER);

        // Buttons panel
        JPanel btnP = new JPanel();
        JButton calc = new JButton("Calculate");
        JButton save = new JButton("Save Payroll");
        btnP.add(calc);
        btnP.add(save);
        add(btnP, BorderLayout.SOUTH);

        calc.addActionListener(a -> calculate(e.getBasicSalary()));
        save.addActionListener(a -> savePayroll());
    }

    private void calculate(double basic) {
        try {
            double allow = Double.parseDouble(allowancesField.getText().trim());
            double ded = Double.parseDouble(deductionsField.getText().trim());
            double net = basic + allow - ded;
            netField.setText(String.format("%.2f", net));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers");
        }
    }

    private void savePayroll() {
        try {
            double allow = Double.parseDouble(allowancesField.getText().trim());
            double ded = Double.parseDouble(deductionsField.getText().trim());
            double net = Double.parseDouble(netField.getText().trim());
            Payroll p = new Payroll(empId, allow, ded, net);
            payrollDao.add(p); // DB save if needed

            // Add to JTable runtime
            payrollModel.addRow(new Object[]{allow, ded, net});

            JOptionPane.showMessageDialog(this, "Payroll saved and displayed!");
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Calculate net salary first");
        }
    }

    private void clearFields() {
        allowancesField.setText("0");
        deductionsField.setText("0");
        netField.setText("");
    }

    public static void main(String[] args) {
        // Example: empId = 1, empName = "Riffa"
        new PayrollFrame(1, "Riffa");
    }
}
