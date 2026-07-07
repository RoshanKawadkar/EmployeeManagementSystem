import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    // Employee Attributes
    private String id;
    private String name;
    private String department;
    private String position;
    private double salary;
    private Date joinDate;

    // Constructor
    public Employee(String id, String name, String department,
                    String position, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        setSalary(salary);
        this.joinDate = new Date();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setSalary(double salary) {

        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid Salary! Salary cannot be negative.");
        }
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }

    // Display Employee Details
    public void displayEmployee() {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        System.out.printf(
                "%-8s %-20s %-15s %-20s ₹%-12.2f %-12s%n",
                id,
                name,
                department,
                position,
                salary,
                sdf.format(joinDate));
    }

    // Convert Object to String
    @Override
    public String toString() {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        return "Employee ID : " + id +
                "\nName       : " + name +
                "\nDepartment : " + department +
                "\nPosition   : " + position +
                "\nSalary     : ₹" + salary +
                "\nJoin Date  : " + sdf.format(joinDate);
    }
}