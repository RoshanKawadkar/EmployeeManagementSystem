import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class EmployeeFileHandler {

    private static final String FILE_NAME = "../data/employees.dat";

    // Save Employee Data
    public static void saveEmployees(ArrayList<Employee> employees) {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(employees);

            System.out.println("\nEmployee data saved successfully.");

        } catch (IOException e) {

            System.out.println("\nError saving employee data!");
            System.out.println(e.getMessage());
        }
    }

    // Load Employee Data
    @SuppressWarnings("unchecked")
    public static ArrayList<Employee> loadEmployees(HashMap<String, Employee> employeeMap) {

        ArrayList<Employee> employees = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            System.out.println("No employee data found. Starting with an empty list.");
            return employees;
        }

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            employees = (ArrayList<Employee>) in.readObject();

            employeeMap.clear();

            for (Employee employee : employees) {

                employeeMap.put(employee.getId(), employee);
            }

            System.out.println("Employee data loaded successfully.");

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error loading employee data!");
            System.out.println(e.getMessage());
        }

        return employees;
    }

    // Export Employee Data to Text File
    public static void exportToText(ArrayList<Employee> employees) {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter("../data/sample_employees.txt"))) {

            writer.println("EMPLOYEE RECORDS");
            writer.println("========================================");

            for (Employee employee : employees) {

                writer.println(employee);
                writer.println("----------------------------------------");
            }

            System.out.println("Employee data exported to sample_employees.txt");

        } catch (IOException e) {

            System.out.println("Error exporting employee data!");
        }
    }
}