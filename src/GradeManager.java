public class GradeManager {// 1. Checks if the score is between 0 and 100
    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    // 2. Converts the number to a letter
    public static char calculateLetterGrade(double score) {
        if (score >= 90) return 'A';
        if (score >= 80) return 'B';
        if (score >= 70) return 'C';
        if (score >= 60) return 'D';
        return 'F';
    }

    // 3. Prints a message based on the letter
    public static void displayPerformanceMessage(char grade) {
        System.out.println("Your grade is: " + grade);
    }public static void executeGradeReport(double score) {
        // 1. Validation Check
        if (!validateScore(score)) {
            System.out.println("Invalid score");
            return; // Stops the method right here
        }

        // 2. If valid, get the grade
        char grade = calculateLetterGrade(score);

        // 3. Pass the grade to the display method
        displayPerformanceMessage(grade);
    }public static void main(String[] args) {
        executeGradeReport(85.5);  // Should print 'B'
        executeGradeReport(-5);    // Should print 'Invalid score'
    }
}
