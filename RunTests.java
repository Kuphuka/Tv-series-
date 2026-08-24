package seriesapp;

import java.util.ArrayList;

public class RunTests {
    
    // ===== INNER CLASS - SeriesModel =====
    static class SeriesModel {
        public String SeriesId;
        public String SeriesName;
        public String SeriesAge;
        public String SeriesNumberOfEpisodes;
        
        public SeriesModel(String SeriesId, String SeriesName, String SeriesAge, String SeriesNumberOfEpisodes) {
            this.SeriesId = SeriesId;
            this.SeriesName = SeriesName;
            this.SeriesAge = SeriesAge;
            this.SeriesNumberOfEpisodes = SeriesNumberOfEpisodes;
        }
    }
    
    // ===== INNER CLASS - Series =====
    static class Series {
        private ArrayList<SeriesModel> seriesList = new ArrayList<>();
        
        public ArrayList<SeriesModel> getSeriesList() {
            return seriesList;
        }
        
        public boolean isValidAgeRestriction(String age) {
            try {
                int ageInt = Integer.parseInt(age);
                return ageInt >= 2 && ageInt <= 18;
            } catch (NumberFormatException e) {
                return false;
            }
        }
    }
    
    // ===== MAIN METHOD =====
    public static void main(String[] args) {
        System.out.println("=== RUNNING SERIES TESTS ===\n");
        
        Series series = new Series();
        series.getSeriesList().add(new SeriesModel("101", "Extreme Sports", "12", "10"));
        series.getSeriesList().add(new SeriesModel("102", "Bargain Hunters", "10", "10"));
        series.getSeriesList().add(new SeriesModel("103", "Home Cooking", "10", "20"));
        
        int passed = 0;
        int total = 7;
        
        // ===== TEST 1: Search Series =====
        System.out.println("TEST 1: Search Series");
        SeriesModel found = null;
        for (SeriesModel s : series.getSeriesList()) {
            if (s.SeriesId.equals("101")) {
                found = s;
                break;
            }
        }
        if (found != null) {
            System.out.println("✅ PASSED");
            passed++;
        } else {
            System.out.println("❌ FAILED");
        }
        
        // ===== TEST 2: Search Not Found =====
        System.out.println("\nTEST 2: Search Not Found");
        found = null;
        for (SeriesModel s : series.getSeriesList()) {
            if (s.SeriesId.equals("999")) {
                found = s;
                break;
            }
        }
        if (found == null) {
            System.out.println("✅ PASSED");
            passed++;
        } else {
            System.out.println("❌ FAILED");
        }
        
        // ===== TEST 3: Update Series =====
        System.out.println("\nTEST 3: Update Series");
        for (SeriesModel s : series.getSeriesList()) {
            if (s.SeriesId.equals("101")) {
                s.SeriesName = "Updated Name";
                s.SeriesAge = "15";
                s.SeriesNumberOfEpisodes = "12";
            }
        }
        boolean updated = false;
        for (SeriesModel s : series.getSeriesList()) {
            if (s.SeriesId.equals("101") && s.SeriesName.equals("Updated Name")) {
                updated = true;
            }
        }
        if (updated) {
            System.out.println("✅ PASSED");
            passed++;
        } else {
            System.out.println("❌ FAILED");
        }
        
        // ===== TEST 4: Delete Series =====
        System.out.println("\nTEST 4: Delete Series");
        int size = series.getSeriesList().size();
        for (int i = 0; i < series.getSeriesList().size(); i++) {
            if (series.getSeriesList().get(i).SeriesId.equals("101")) {
                series.getSeriesList().remove(i);
                break;
            }
        }
        if (series.getSeriesList().size() == size - 1) {
            System.out.println("✅ PASSED");
            passed++;
        } else {
            System.out.println("❌ FAILED");
        }
        
        // ===== TEST 5: Delete Not Found =====
        System.out.println("\nTEST 5: Delete Not Found");
        size = series.getSeriesList().size();
        boolean deleted = false;
        for (int i = 0; i < series.getSeriesList().size(); i++) {
            if (series.getSeriesList().get(i).SeriesId.equals("999")) {
                series.getSeriesList().remove(i);
                deleted = true;
                break;
            }
        }
        if (!deleted && series.getSeriesList().size() == size) {
            System.out.println("✅ PASSED");
            passed++;
        } else {
            System.out.println("❌ FAILED");
        }
        
        // ===== TEST 6: Valid Ages =====
        System.out.println("\nTEST 6: Valid Ages");
        boolean allValid = true;
        String[] validAges = {"2", "10", "18", "15", "12"};
        for (String age : validAges) {
            if (!series.isValidAgeRestriction(age)) {
                allValid = false;
            }
        }
        if (allValid) {
            System.out.println("✅ PASSED");
            passed++;
        } else {
            System.out.println("❌ FAILED");
        }
        
        // ===== TEST 7: Invalid Ages =====
        System.out.println("\nTEST 7: Invalid Ages");
        boolean allInvalid = true;
        String[] invalidAges = {"1", "19", "-5", "0", "Ten", "abc", ""};
        for (String age : invalidAges) {
            if (series.isValidAgeRestriction(age)) {
                allInvalid = false;
            }
        }
        if (allInvalid) {
            System.out.println("✅ PASSED");
            passed++;
        } else {
            System.out.println("❌ FAILED");
        }
        
        // ===== RESULTS =====
        System.out.println("\n========================================");
        System.out.println("RESULTS: " + passed + " / " + total + " tests passed!");
        if (passed == total) {
            System.out.println("🎉 ALL TESTS PASSED! 🎉");
        } else {
            System.out.println("⚠️ " + (total - passed) + " test(s) failed.");
        }
        System.out.println("========================================");
    }
}