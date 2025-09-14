package com.payroll.dao;

import com.payroll.model.Payroll;
import com.payroll.util.DBConnection;

import java.sql.*;

public class PayrollDAO {

    public void add(Payroll p) {
        String sql = "INSERT INTO payroll (emp_id, allowances, deductions, net_salary) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getEmpId());
            ps.setDouble(2, p.getAllowances());
            ps.setDouble(3, p.getDeductions());
            ps.setDouble(4, p.getNetSalary());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
