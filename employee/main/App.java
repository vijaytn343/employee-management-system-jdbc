package employee.main;

import java.util.Scanner;
import java.util.List;

import employee.model.Employee;
import employee.service.EmployeeService;
import employee.service.EmployeeServiceImpl;

public class App {

    private final Scanner scan = new Scanner(System.in);
    private final EmployeeService service = new EmployeeServiceImpl();

    public static void main(String[] args) {
        new App().start();
    }

    private void start() {
        while (true) {
            System.out.println("\n=== EMPLOYEE PAYROLL MANAGEMENT ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {
                case 1 -> addFlow();
                case 2 -> listFlow();
                case 3 -> updateSalaryFlow();
                case 4 -> deleteFlow();
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    // Add employee
    private void addFlow() {
         System.out.print("Enter id: ");
        int id;
        try {
            id = Integer.parseInt(scan.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid id!");
            return;
        }
        System.out.print("Enter name: ");
        String name = scan.nextLine();

        System.out.print("Enter salary: ");
        double salary;
        try {
            salary = Double.parseDouble(scan.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid salary!");
            return;
        }

        System.out.print("Enter department: ");
        String department = scan.nextLine();

        Employee employee = service.addEmployee(id,name, salary, department);
        System.out.println(employee != null ? "Added: " + employee : "Failed");
    }

    // List all employees
    private void listFlow() {
        List<Employee> list = service.getAllEmployees();

        if (list == null || list.isEmpty()) {
            System.out.println("No employees found");
        } else {
            for (Employee emp : list) {
                System.out.println(emp);
            }
        }
    }

    // Update salary
    private void updateSalaryFlow() {
        System.out.print("Enter id: ");
        int id;
        try {
            id = Integer.parseInt(scan.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid id!");
            return;
        }

        System.out.print("Enter new salary: ");
        double salary;
        try {
            salary = Double.parseDouble(scan.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid salary!");
            return;
        }

        boolean result = service.changeSalary(id, salary);
        System.out.println(result ? "Success" : "Failure");
    }

    // Delete employee
    private void deleteFlow() {
        System.out.print("Enter id: ");
        int id;
        try {
            id = Integer.parseInt(scan.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid id!");
            return;
        }

        boolean result = service.removeEmployee(id);
        System.out.println(result ? "Success" : "Failure");
    }
}
