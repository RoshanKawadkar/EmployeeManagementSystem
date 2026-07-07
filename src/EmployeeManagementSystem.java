
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class EmployeeManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Employee> employees = new ArrayList<>();
    static HashMap<String, Employee> employeeMap = new HashMap<>();

    public static void main(String[] args) {

        employees = EmployeeFileHandler.loadEmployees(employeeMap);

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Reports");
            System.out.println("7. Save Employee Data");
            System.out.println("8. Load Employee Data");
            System.out.println("9. Exit");

            System.out.print("Enter Choice : ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid Input! Enter Number : ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    deleteEmployee();
                    break;

                case 6:
                    EmployeeReportGenerator.generateCompleteReport(employees);
                    break;

                case 7:
                    EmployeeFileHandler.saveEmployees(employees);
                    break;

                case 8:
                    employees = EmployeeFileHandler.loadEmployees(employeeMap);
                    break;

                case 9:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        sc.close();
    }

    // Add Employee
    static void addEmployee() {

        System.out.print("Enter Employee ID : ");
        String id = sc.nextLine();

        if (employeeMap.containsKey(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Department : ");
        String department = sc.nextLine();

        System.out.print("Enter Position : ");
        String position = sc.nextLine();

        double salary;

        while (true) {

            try {

                System.out.print("Enter Salary : ");
                salary = Double.parseDouble(sc.nextLine());

                if (salary >= 0) {
                    break;
                }

                System.out.println("Salary must be positive.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid Salary!");
            }
        }

        Employee employee
                = new Employee(id, name, department, position, salary);

        employees.add(employee);
        employeeMap.put(id, employee);

        System.out.println("Employee Added Successfully!");
    }

    // View Employees
    static void viewEmployees() {

        if (employees.isEmpty()) {

            System.out.println("No Employee Found!");
            return;
        }

        System.out.printf("%-8s %-20s %-15s %-18s %-12s %-12s%n",
                "ID",
                "Name",
                "Department",
                "Position",
                "Salary",
                "Join Date");

        System.out.println("--------------------------------------------------------------------------------");

        for (Employee employee : employees) {

            employee.displayEmployee();
        }
    }

    // Search Employee
    static void searchEmployee() {

        if (employees.isEmpty()) {
            System.out.println("No Employee Records Found!");
            return;
        }

        System.out.println("\n===== SEARCH EMPLOYEE =====");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Department");
        System.out.print("Enter Choice : ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:

                System.out.print("Enter Employee ID : ");
                String id = sc.nextLine();

                Employee emp = employeeMap.get(id);

                if (emp != null) {

                    System.out.println("\nEmployee Found");
                    System.out.println("---------------------------------------------");
                    System.out.println(emp);

                } else {

                    System.out.println("Employee Not Found.");
                }

                break;

            case 2:

                System.out.print("Enter Employee Name : ");
                String name = sc.nextLine().toLowerCase();

                boolean foundName = false;

                for (Employee employee : employees) {

                    if (employee.getName().toLowerCase().contains(name)) {

                        System.out.println("---------------------------------------------");
                        System.out.println(employee);
                        foundName = true;
                    }
                }

                if (!foundName) {

                    System.out.println("No Employee Found.");
                }

                break;

            case 3:

                System.out.print("Enter Department : ");
                String department = sc.nextLine().toLowerCase();

                boolean foundDepartment = false;

                for (Employee employee : employees) {

                    if (employee.getDepartment().toLowerCase().contains(department)) {

                        System.out.println("---------------------------------------------");
                        System.out.println(employee);
                        foundDepartment = true;
                    }
                }

                if (!foundDepartment) {

                    System.out.println("No Employee Found.");
                }

                break;

            default:
                System.out.println("Invalid Choice!");
        }
    }

    // Update Employee
    static void updateEmployee() {

        System.out.print("Enter Employee ID : ");
        String id = sc.nextLine();

        Employee employee = employeeMap.get(id);

        if (employee == null) {

            System.out.println("Employee Not Found.");
            return;
        }

        System.out.print("Enter New Name : ");
        employee.setName(sc.nextLine());

        System.out.print("Enter New Department : ");
        employee.setDepartment(sc.nextLine());

        System.out.print("Enter New Position : ");
        employee.setPosition(sc.nextLine());

        while (true) {

            try {

                System.out.print("Enter New Salary : ");
                double salary = Double.parseDouble(sc.nextLine());

                if (salary >= 0) {

                    employee.setSalary(salary);
                    break;
                }

                System.out.println("Salary must be positive.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid Salary!");
            }
        }

        System.out.println("Employee Updated Successfully!");
    }

    // Delete Employee
    static void deleteEmployee() {

        System.out.print("Enter Employee ID : ");
        String id = sc.nextLine();

        Employee employee = employeeMap.get(id);

        if (employee == null) {

            System.out.println("Employee Not Found.");
            return;
        }

        employees.remove(employee);
        employeeMap.remove(id);

        System.out.println("Employee Deleted Successfully!");
    }

}
