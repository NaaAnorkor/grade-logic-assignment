public class GradeManager {

    public static void main(String[] args) {
        // --- Testing Part 1 ---
        System.out.println("--- Grade Report Tests ---");
        executeGradeReport(85.5);
        executeGradeReport(-5);

        // --- Testing Part 2 (Question 2) ---
        System.out.println("\n--- Average Calculation Tests ---");

        // Test Version 1: Two scores
        double avg2 = calculateClassAverage(90.0, 80.0);
        System.out.println("Average of 2 scores: " + avg2);

        // Test Version 2: Three scores
        double avg3 = calculateClassAverage(70.0, 80.0, 90.0);
        System.out.println("Average of 3 scores: " + avg3);

        // Test Version 3: Array of scores
        double[] scoreArray = {85.0, 92.0, 78.0, 88.0};
        double avgArray = calculateClassAverage(scoreArray);
        System.out.println("Average of array: " + avgArray);
    }

    // --- QUESTION 1 METHODS ---

    public static void executeGradeReport(double score) {
        if (!validateScore(score)) {
            System.out.println("Invalid score");
            return;
        }
        char grade = calculateLetterGrade(score);
        displayPerformanceMessage(grade);
    }

    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static char calculateLetterGrade(double score) {
        if (score >= 90) return 'A';
        if (score >= 80) return 'B';
        if (score >= 70) return 'C';
        if (score >= 60) return 'D';
        return 'F';
    }

    public static void displayPerformanceMessage(char grade) {
        System.out.println("Your grade is: " + grade);
    }

    // --- QUESTION 2 METHODS (Method Overloading) ---

    public static double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2;
    }

    public static double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3;
    }

    public static double calculateClassAverage(double[] scores) {
        double sum = 0;
        for (double score : scores) {
            sum += score;
        }
        return sum / scores.length;
    }
}