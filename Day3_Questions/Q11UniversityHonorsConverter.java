/*
11. University Ending Score & Honors Standing Converter
Scenario
At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
1. Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
2. Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
Problem Requirement
Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
Sample Input


Marks: 92, 88, 90
Sample Output
 */


import java.util.Scanner;

public class Q11UniversityHonorsConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Subject 1 marks: ");
        double firstSubjectMarks = scanner.nextDouble();
        System.out.print("Subject 2 marks: ");
        double secondSubjectMarks = scanner.nextDouble();
        System.out.print("Subject 3 marks: ");
        double thirdSubjectMarks = scanner.nextDouble();

        if (firstSubjectMarks < 0 || firstSubjectMarks > 100
                || secondSubjectMarks < 0 || secondSubjectMarks > 100
                || thirdSubjectMarks < 0 || thirdSubjectMarks > 100) {
            System.out.println("Invalid marks. Enter marks between 0 and 100.");
        } else {
            double percentage = (firstSubjectMarks + secondSubjectMarks + thirdSubjectMarks) / 3.0;
            double tenPointScore = percentage / 10.0;
            String standing;

            if (firstSubjectMarks < 40 || secondSubjectMarks < 40 || thirdSubjectMarks < 40) {
                standing = "Fail";
            } else if (tenPointScore >= 8.5 && firstSubjectMarks >= 50
                    && secondSubjectMarks >= 50 && thirdSubjectMarks >= 50) {
                standing = "First Division with Distinction";
            } else if (tenPointScore >= 6.0) {
                standing = "First Division";
            } else if (tenPointScore >= 4.0) {
                standing = "Pass";
            } else {
                standing = "Fail";
            }

            System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                    percentage, tenPointScore, standing);
        }

        scanner.close();
    }
}