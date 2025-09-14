package com.payroll.model;

public class Employee {
    private int id;
    private String name;
    private String designation;
    private double basicSalary;

    public Employee() {}

    public Employee(int id, String name, String designation, double basicSalary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }

    public Employee(String name, String designation, double basicSalary) {
        this.name = name;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }
}
