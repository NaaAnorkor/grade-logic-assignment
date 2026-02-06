public static void main(String[] args) {
    // Testing Version 1 (2 params)
    System.out.println("Average of 2: " + GradeManager.calculateClassAverage(80, 90));

    // Testing Version 2 (3 params)
    System.out.println("Average of 3: " + GradeManager.calculateClassAverage(70, 80, 90));

    // Testing Version 3 (Array)
    double[] myScores = {95, 88, 72, 91, 84};
    System.out.println("Average of Array: " + GradeManager.calculateClassAverage(myScores));
}