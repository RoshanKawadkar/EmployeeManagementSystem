
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class EmployeeReportGenerator {

    // Generate Complete Report
    public static void generateCompleteReport(ArrayList<Employee> employees) {

        if (employees.isEmpty()) {
            System.out.println("\nNo employee records found.");
            return;
        }

        salaryStatistics(employees);
        departmentSummary(employees);
    }

    // Salary Statistics
    public static void salaryStatistics(ArrayList<Employee> employees) {

        double totalSalary = 0;
        double highestSalary = employees.get(0).getSalary();
        double lowestSalary = employees.get(0).getSalary();

        Employee highestEmployee = employees.get(0);
        Employee lowestEmployee = employees.get(0);

        for (Employee employee : employees) {

            totalSalary += employee.getSalary();

            if (employee.getSalary() > highestSalary) {
                highestSalary = employee.getSalary();
                highestEmployee = employee;
            }

            if (employee.getSalary() < lowestSalary) {
                lowestSalary = employee.getSalary();
                lowestEmployee = employee;
            }
        }

        double averageSalary = totalSalary / employees.size();

        System.out.println("\n========== SALARY REPORT ==========");

        System.out.println("Total Employees : " + employees.size());

        System.out.printf("Total Salary    : ₹%.2f%n", totalSalary);

        System.out.printf("Average Salary  : ₹%.2f%n", averageSalary);

        System.out.printf("Highest Salary  : ₹%.2f (%s)%n",
                highestSalary,
                highestEmployee.getName());

        System.out.printf("Lowest Salary   : ₹%.2f (%s)%n",
                lowestSalary,
                lowestEmployee.getName());
    }

    // Department Summary
    public static void departmentSummary(ArrayList<Employee> employees) {

        HashMap<String, Integer> departmentCount = new HashMap<>();

        HashMap<String, Double> departmentSalary = new HashMap<>();

        for (Employee employee : employees) {

            String department = employee.getDepartment();

            departmentCount.put(
                    department,
                    departmentCount.getOrDefault(department, 0) + 1);

            departmentSalary.put(
                    department,
                    departmentSalary.getOrDefault(department, 0.0)
                            + employee.getSalary());
        }

        System.out.println("\n======= DEPARTMENT SUMMARY =======");

        for (Map.Entry<String, Integer> entry : departmentCount.entrySet()) {

            String department = entry.getKey();

            int count = entry.getValue();

            double average =
                    departmentSalary.get(department) / count;

            System.out.printf(
                    "%-15s : %2d Employee(s) | Average Salary : ₹%.2f%n",
                    department,
                    count,
                    average);
        }
    }

    // Employee Count Report
    public static void employeeCount(ArrayList<Employee> employees) {

        System.out.println("\nTotal Employees : " + employees.size());
    }
}

