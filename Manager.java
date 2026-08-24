package seriesapp;

/*
 * AI DISCLOSURE: 
 * This code was developed with assistance from AI tools (DeepSeek).
 * All code has been reviewed, analyzed, and understood by the student.
 * Date: 2026-08-22
 */

// Manager extends Employee - demonstrates INHERITANCE
public class Manager extends Employee {
    // Additional fields specific to Manager
    private int teamSize;
    private String managementLevel;
    
    // Constructor
    public Manager(String employeeId, String name, double salary, String department, 
                   int teamSize, String managementLevel) {
        // Call parent constructor
        super(employeeId, name, salary, department);
        this.teamSize = teamSize;
        this.managementLevel = managementLevel;
    }
    
    // Getters and Setters
    public int getTeamSize() { return teamSize; }
    public String getManagementLevel() { return managementLevel; }
    public void setTeamSize(int teamSize) { this.teamSize = teamSize; }
    public void setManagementLevel(String managementLevel) { this.managementLevel = managementLevel; }
    
    // Override displayInfo - demonstrates POLYMORPHISM
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Team Size: " + teamSize);
        System.out.println("Management Level: " + managementLevel);
        System.out.println("Bonus: R" + String.format("%.2f", calculateBonus()));
    }
    
    // Additional method specific to Manager
    public double calculateBonus() {
        return getSalary() * 0.15; // 15% bonus
    }
}