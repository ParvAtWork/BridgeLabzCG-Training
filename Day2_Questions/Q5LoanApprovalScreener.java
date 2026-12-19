/*
5. Three-Factor Loan Approval Risk Tier Screener
Scenario
At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.
Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
1. Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
2. Verdict: Print full decision label.
Problem Requirement
Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
Sample Input


Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
Sample Output


Loan Decision: Approved (Prime 9.0%)
 */

import java.util.Scanner;

public class Q5LoanApprovalScreener {
    private static final int MIN_SCORE = 0;
    private static final int MAX_SCORE = 900;
    private static final int REJECT_BELOW_SCORE = 600;
    private static final int PRIME_MIN_SCORE = 750;

    private static final double PRIME_MAX_DEBT_RATIO = 40.5;
    private static final double STANDARD_MAX_DEBT_RATIO = 35.0;

    private static final double STANDARD_MIN_INCOME = 400000.0;

    private static final String REJECTED = "Rejected";
    private static final String APPROVED_PRIME = "Approved (Prime 9.0%)";
    private static final String APPROVED_STANDARD = "Approved (Standard 11.5%)";
    private static final String MANUAL_REVIEW = "Manual Review";

    public static String screenLoan(int creditScore, double annualIncome, double debtRatio) {
        if (creditScore < REJECT_BELOW_SCORE) {
            return REJECTED;
        }
        if (creditScore >= PRIME_MIN_SCORE && debtRatio <= PRIME_MAX_DEBT_RATIO) {
            return APPROVED_PRIME;
        }
        if (creditScore < PRIME_MIN_SCORE
                && debtRatio <= STANDARD_MAX_DEBT_RATIO
                && annualIncome >= STANDARD_MIN_INCOME) {
            return APPROVED_STANDARD;
        }
        return MANUAL_REVIEW;
    }
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Credit Score (0-900): ");
            int creditScore = scanner.nextInt();

            if (creditScore < MIN_SCORE || creditScore > MAX_SCORE) {
                System.out.println("Invalid credit score. Enter a value between 0 and 900.");
                return;
            }
            System.out.print("Annual Income (Rs): ");
            double annualIncome = scanner.nextDouble();

            System.out.print("Debt Ratio (%): ");
            double debtRatio = scanner.nextDouble();

            String decision = screenLoan(creditScore, annualIncome, debtRatio);
            System.out.println("Loan Decision: " + decision);
        }
    }

}

