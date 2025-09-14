package com.payroll.ui;

import com.payroll.dao.EmployeeDAO;
import com.payroll.model.Employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeFrame extends JFrame {
    private EmployeeDAO dao = new EmployeeDAO();
    private JTable table;
    private DefaultTableModel model;

    public EmployeeFrame() {
        setTitle("Employee Management");
        setSize(720,420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        init();
        loadEmployees();
    }

    private void init() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton delBtn = new JButton("Delete");
        JButton refreshBtn = new JButton("Refresh");
        JButton payrollBtn = new JButton("Payroll");
        top.add(addBtn);
        top.add(editBtn);
        top.add(delBtn);
        top.add(refreshBtn);
        top.add(payrollBtn);

        String[] cols = {"ID","Name","Designation","Basic Salary"};
        model = new DefaultTableModel(cols,0) {
            public boolean isCellEditable(int row, int column){ return false; }
        };
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);

        add(top, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);

        addBtn.addActionListener(e -> openAddDialog());
        refreshBtn.addActionListener(e -> loadEmployees());
        delBtn.addActionListener(e -> deleteSelected());
        editBtn.addActionListener(e -> openEditDialog());
        payrollBtn.addActionListener(e -> openPayroll());
    }

    private void loadEmployees() {
        model.setRowCount(0);
        List<Employee> list = dao.getAll();
        for (Employee e : list) {
            model.addRow(new Object[]{e.getId(), e.getName(), e.getDesignation(), e.getBasicSalary()});
        }
    }

    private void openAddDialog() {
        EmployeeFormDialog d = new EmployeeFormDialog(this, "Add Employee", null);
        d.setVisible(true);
        if (d.isSaved()) loadEmployees();
    }

    private void openEditDialog() {
        int r = table.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this,"Select row"); return; }
        int id = (int) model.getValueAt(r,0);
        Employee e = dao.getById(id);
        if (e == null) return;
        EmployeeFormDialog d = new EmployeeFormDialog(this, "Edit Employee", e);
        d.setVisible(true);
        if (d.isSaved()) loadEmployees();
    }

    private void deleteSelected() {
        int r = table.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this,"Select row"); return; }
        int id = (int) model.getValueAt(r,0);
        int ans = JOptionPane.showConfirmDialog(this,"Delete employee ID "+id+" ?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (ans == JOptionPane.YES_OPTION) {
            dao.delete(id);
            loadEmployees();
        }
    }

    private void openPayroll() {
        int r = table.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this,"Select employee"); return; }
        int id = (int) model.getValueAt(r,0);
        String name = (String) model.getValueAt(r,1);
        new PayrollFrame(id, name).setVisible(true);
    }
}
