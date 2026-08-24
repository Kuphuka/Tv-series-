package seriesapp;

/*
 * AI DISCLOSURE: 
 * This code was developed with assistance from AI tools (DeepSeek).
 * All code has been reviewed, analyzed, and understood by the student.
 * Date: 2026-08-22
 */

public class Employee {
    // Private fields - Information Hiding
    private String employeeId;
    private String name;
    private double salary;
    private String department;
    
    // Constructor
    public Employee(String employeeId, String name, double salary, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }
    
    // Getters and Setters - Controlled access
    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public String getDepartment() { return department; }
    
    public void setSalary(double salary) { this.salary = salary; }
    public void setDepartment(String department) { this.department = department; }
    
    // Display employee information
    public void displayInfo() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: R" + String.format("%.2f", salary));
        System.out.println("Department: " + department);
    }
    
    // Calculate yearly salary
    public double calculateYearlySalary() {
        return salary * 12;
    }
}