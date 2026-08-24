/*
 * AI DISCLOSURE: 
 * This code was developed with assistance from AI tools (DeepSeek).
 * All code has been reviewed, analyzed, and understood by the student.
 * Date: 2026-08-21
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    
    public void displayMenu() {
        System.out.println("\nLATEST SERIES – 2025");
        System.out.println("***********************************************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        
        String choice = scanner.nextLine();
        
        if (choice.equals("1")) {
            showMenuOptions();
        } else {
            exitSeriesApplication();
        }
    }
    
    private void showMenuOptions() {
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report – 2025");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1": captureSeries(); break;
                case "2": searchSeries(); break;
                case "3": updateSeries(); break;
                case "4": deleteSeries(); break;
                case "5": seriesReport(); break;
                case "6": exitSeriesApplication(); return;
                default: System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    public boolean isValidAgeRestriction(String age) {
        try {
            int ageInt = Integer.parseInt(age);
            return ageInt >= 2 && ageInt <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public String getValidAgeRestriction() {
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String age = scanner.nextLine();
            
            if (isValidAgeRestriction(age)) {
                return age;
            } else {
                System.out.println("You have entered an incorrect series age!!");
                System.out.print("Please re-enter the series age >> ");
            }
        }
    }
    
    public void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("**************************");
        
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        for (SeriesModel existing : seriesList) {
            if (existing.SeriesId.equals(id)) {
                System.out.println("Series ID " + id + " already exists!");
                returnToMenu();
                return;
            }
        }
        
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        String age = getValidAgeRestriction();
        
        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();
        
        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
        returnToMenu();
    }
    
    public void searchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String id = scanner.nextLine();
        
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(id)) {
                System.out.println("\nSERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                returnToMenu();
                return;
            }
        }
        
        System.out.println("Series with Series Id: " + id + " was not found!");
        returnToMenu();
    }
    
    public void updateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = scanner.nextLine();
        
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(id)) {
                System.out.print("Enter the series name: ");
                series.SeriesName = scanner.nextLine();
                
                System.out.print("Enter the age restriction: ");
                String age = scanner.nextLine();
                while (!isValidAgeRestriction(age)) {
                    System.out.println("You have entered an incorrect series age!!");
                    System.out.print("Please re-enter the series age >> ");
                    age = scanner.nextLine();
                }
                series.SeriesAge = age;
                
                System.out.print("Enter the number of episodes: ");
                series.SeriesNumberOfEpisodes = scanner.nextLine();
                
                System.out.println("Series updated successfully!");
                returnToMenu();
                return;
            }
        }
        
        System.out.println("Series with Series Id: " + id + " was not found!");
        returnToMenu();
    }
    
    public void deleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String id = scanner.nextLine();
        
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).SeriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
                String confirm = scanner.nextLine();
                
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                } else {
                    System.out.println("Delete operation cancelled.");
                }
                returnToMenu();
                return;
            }
        }
        
        System.out.println("Series with Series Id: " + id + " was not found!");
        returnToMenu();
    }
    
    public void seriesReport() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SERIES REPORT - 2025");
        System.out.println("=".repeat(50));
        
        if (seriesList.isEmpty()) {
            System.out.println("No series found in the system.");
        } else {
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel s = seriesList.get(i);
                System.out.println("\nSeries " + (i + 1));
                System.out.println("-".repeat(30));
                System.out.println("SERIES ID: " + s.SeriesId);
                System.out.println("SERIES NAME: " + s.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            }
        }
        returnToMenu();
    }
    
    public void exitSeriesApplication() {
        System.out.println("Thank you for using the TV Series Management Application. Goodbye!");
        System.exit(0);
    }
    
    private void returnToMenu() {
        System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            exitSeriesApplication();
        }
    }
    
    public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }
}
