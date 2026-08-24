package seriesapp;

/*
 * AI DISCLOSURE: 
 * This code was developed with assistance from AI tools (DeepSeek).
 * All code has been reviewed, analyzed, and understood by the student.
 * Date: 2026-08-22
 */

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManager {
    // Array - using ArrayList to store employees
    private ArrayList<Employee> employees = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    
    public void run() {
        System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
        System.out.println("1. Add Employee");
        System.out.println("2. Add Manager");
        System.out.println("3. Display All Employees");
        System.out.println("4. Search Employee");
        System.out.println("5. Update Salary");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
        
        String choice = scanner.nextLine();
        
        // Switch statement for menu options
        switch (choice) {
            case "1": addEmployee(); break;
            case "2": addManager(); break;
            case "3": displayAll(); break;
            case "4": searchEmployee(); break;
            case "5": updateSalary(); break;
            case "6": System.out.println("Goodbye!"); System.exit(0);
            default: System.out.println("Invalid choice!"); run();
        }
    }
    
    // Add Employee - demonstrates array usage
    private void addEmployee() {
        System.out.print("Enter Employee ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        
        employees.add(new Employee(id, name, salary, dept));
        System.out.println("Employee added successfully!");
        continuePrompt();
    }
    
    // Add Manager - demonstrates inheritance
    private void addManager() {
        System.out.print("Enter Manager ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        System.out.print("Enter Team Size: ");
        int teamSize = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Management Level (Senior/Mid/Junior): ");
        String level = scanner.nextLine();
        
        employees.add(new Manager(id, name, salary, dept, teamSize, level));
        System.out.println("Manager added successfully!");
        continuePrompt();
    }
    
    // Display All Employees - demonstrates loops
    private void displayAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            System.out.println("\n=== EMPLOYEE LIST ===");
            // For-each loop - demonstrates loops
            for (int i = 0; i < employees.size(); i++) {
                System.out.println("\nEmployee " + (i + 1) + ":");
                employees.get(i).displayInfo();
                System.out.println("Yearly Salary: R" + String.format("%.2f", employees.get(i).calculateYearlySalary()));
                System.out.println("-".repeat(30));
            }
        }
        continuePrompt();
    }
    
    // Search Employee - demonstrates loops
    private void searchEmployee() {
        System.out.print("Enter Employee ID to search: ");
        String id = scanner.nextLine();
        
        // For-each loop
        for (Employee emp : employees) {
            if (emp.getEmployeeId().equals(id)) {
                emp.displayInfo();
                continuePrompt();
                return;
            }
        }
        System.out.println("Employee not found!");
        continuePrompt();
    }
    
    // Update Salary - demonstrates setters
    private void updateSalary() {
        System.out.print("Enter Employee ID to update salary: ");
        String id = scanner.nextLine();
        
        for (Employee emp : employees) {
            if (emp.getEmployeeId().equals(id)) {
                System.out.print("Enter new salary: ");
                double newSalary = Double.parseDouble(scanner.nextLine());
                emp.setSalary(newSalary);  // Using setter
                System.out.println("Salary updated successfully!");
                continuePrompt();
                return;
            }
        }
        System.out.println("Employee not found!");
        continuePrompt();
    }
    
    private void continuePrompt() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
        run();
    }
    
    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();
        manager.run();
    }
}