package com.payroll.ui;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;

import javax.swing.*;
import java.awt.*;

public class EmployeeFormDialog extends JDialog {
    private JTextField nameField, desgField, salaryField;
    private boolean saved = false;
    private EmployeeDAO dao = new EmployeeDAO();
    private Employee emp;

    public EmployeeFormDialog(Frame owner, String title, Employee emp) {
        super(owner, title, true);
        this.emp = emp;
        init();
        if (emp != null) populate();
        setSize(350,220);
        setLocationRelativeTo(owner);
    }

    private void init() {
        setLayout(new BorderLayout());
        JPanel p = new JPanel(new GridLayout(3,2,8,8));
        p.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        p.add(new JLabel("Name:"));
        nameField = new JTextField();
        p.add(nameField);
        p.add(new JLabel("Designation:"));
        desgField = new JTextField();
        p.add(desgField);
        p.add(new JLabel("Basic Salary:"));
        salaryField = new JTextField();
        p.add(salaryField);
        add(p, BorderLayout.CENTER);

        JPanel btnP = new JPanel();
        JButton save = new JButton("Save");
        JButton cancel = new JButton("Cancel");
        btnP.add(save);
        btnP.add(cancel);
        add(btnP, BorderLayout.SOUTH);

        save.addActionListener(e -> save());
        cancel.addActionListener(e -> dispose());
    }

    private void populate() {
        nameField.setText(emp.getName());
        desgField.setText(emp.getDesignation());
        salaryField.setText(String.valueOf(emp.getBasicSalary()));
    }

    private void save() {
        String name = nameField.getText().trim();
        String desg = desgField.getText().trim();
        double sal;
        try {
            sal = Double.parseDouble(salaryField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Enter valid salary");
            return;
        }
        if (name.isEmpty()) { JOptionPane.showMessageDialog(this,"Enter name"); return; }
        if (emp == null) {
            dao.add(new Employee(name,desg,sal));
        } else {
            emp.setName(name);
            emp.setDesignation(desg);
            emp.setBasicSalary(sal);
            dao.update(emp);
        }
        saved = true;
        dispose();
    }

    public boolean isSaved() { return saved; }
}
