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
    }// Version 1: Two scores
    public static double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2;
    }

    // Version 2: Three scores
    public static double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3;
    }

    // Version 3: An array of scores (any amount)
    public static double calculateClassAverage(double[] scores) {
        double sum = 0;
        // This "for-each" loop adds every number in the array together
        for (double score : scores) {
            sum += score;
        }
        // sum divided by the number of items in the array
        return sum / scores.length;
    }
}
