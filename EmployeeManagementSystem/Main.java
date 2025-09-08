package com.employee;

import com.employee.services.EmployeeService;
import com.employee.models.Employee;
import com.employee.models.Department;
import java.util.Scanner;

public class Main {
    private static EmployeeService employeeService = new EmployeeService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Employee Management System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    updateEmployee();
                    break;
                case 3:
                    deleteEmployee();
                    break;
                case 4:
                    viewEmployee();
                    break;
                case 5:
                    listAllEmployees();
                    break;
                case 6:
                    addDepartment();
                    break;
                case 7:
                    calculateSalary();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n1. Add Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Delete Employee");
        System.out.println("4. View Employee Details");
        System.out.println("5. List All Employees");
        System.out.println("6. Add Department");
        System.out.println("7. Calculate Salary");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void addEmployee() {
        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        System.out.print("Enter position: ");
        String position = scanner.nextLine();
        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        
        Employee employee = new Employee(name, email, phone, department, position, salary);
        boolean success = employeeService.addEmployee(employee);
        
        if (success) {
            System.out.println("Employee added successfully! ID: " + employee.getEmployeeId());
        } else {
            System.out.println("Failed to add employee.");
        }
    }
    
    private static void updateEmployee() {
        System.out.print("Enter employee ID: ");
        String employeeId = scanner.nextLine();
        
        Employee employee = employeeService.getEmployee(employeeId);
        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }
        
        System.out.print("Enter new name (current: " + employee.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) employee.setName(name);
        
        System.out.print("Enter new email (current: " + employee.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) employee.setEmail(email);
        
        System.out.print("Enter new salary (current: " + employee.getSalary() + "): ");
        String salaryStr = scanner.nextLine();
        if (!salaryStr.isEmpty()) {
            employee.setSalary(Double.parseDouble(salaryStr));
        }
        
        boolean success = employeeService.updateEmployee(employee);
        if (success) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Failed to update employee.");
        }
    }
    
    private static void deleteEmployee() {
        System.out.print("Enter employee ID to delete: ");
        String employeeId = scanner.nextLine();
        
        boolean success = employeeService.deleteEmployee(employeeId);
        if (success) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found.");
        }
    }
    
    private static void viewEmployee() {
        System.out.print("Enter employee ID: ");
        String employeeId = scanner.nextLine();
        
        Employee employee = employeeService.getEmployee(employeeId);
        if (employee != null) {
            System.out.println(employee);
        } else {
            System.out.println("Employee not found.");
        }
    }
    
    private static void listAllEmployees() {
        System.out.println("All Employees:");
        employeeService.getAllEmployees().forEach(System.out::println);
    }
    
    private static void addDepartment() {
        System.out.print("Enter department name: ");
        String name = scanner.nextLine();
        System.out.print("Enter department head: ");
        String head = scanner.nextLine();
        
        Department department = new Department(name, head);
        boolean success = employeeService.addDepartment(department);
        
        if (success) {
            System.out.println("Department added successfully!");
        } else {
            System.out.println("Failed to add department.");
        }
    }
    
    private static void calculateSalary() {
        System.out.print("Enter employee ID: ");
        String employeeId = scanner.nextLine();
        
        Double salary = employeeService.calculateSalary(employeeId);
        if (salary != null) {
            System.out.println("Calculated salary: $" + salary);
        } else {
            System.out.println("Employee not found.");
        }
    }
}
