/*6. Quadratic Equation Roots Nature and Value Finder
        Scenario
        Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (b*b - 4*a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).
        Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
        1. Discriminant: D = b*b - 4*a*c (with a != 0).
        2. Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.
        Problem Requirement
        Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
        Sample Input


        Coefficients: a = 1, b = -5, c = 6
        Sample Output


        Discriminant: 1.00 | Nature: Two Real Roots
        Root 1: 3.00 | Root 2: 2.00
*/


import java.util.Locale;
import java.util.Scanner;

public class Q6QuadraticRoots {
    private static final String TWO_REAL_ROOTS = "Two Real Roots";
    private static final String ONE_REPEATED_ROOT = "One Repeated Root";
    private static final String NO_REAL_ROOTS = "Complex (No Real Roots) ";

    public static double calculateDiscriminant(double a, double b, double c) {
        return b * b - 4 * a * c;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a: ");
            double a = scanner.nextDouble();

            System.out.print("Enter b: ");
            double b = scanner.nextDouble();

            System.out.print("Enter c: ");
            double c = scanner.nextDouble();

            if (a == 0) {
                System.out.println("Invalid input: 'a' must not be 0 for a quadratic equation.");
                return;
            }

            double discriminant = calculateDiscriminant(a, b, c);

            if (discriminant > 0) {
                double sqrtD = Math.sqrt(discriminant);
                double root1 = (-b + sqrtD) / (2 * a);
                double root2 = (-b - sqrtD) / (2 * a);

                System.out.printf(Locale.US, "Discriminant: %.2f | Nature: %s%n",
                        discriminant, TWO_REAL_ROOTS);
                System.out.printf(Locale.US, "Root 1: %.2f | Root 2: %.2f%n", root1, root2);

            } else if (discriminant == 0) {
                // "+ 0.0" converts -0.0 into 0.0 so we never print "-0.00"
                double root = (-b / (2 * a)) + 0.0;

                System.out.printf(Locale.US, "Discriminant: %.2f | Nature: %s%n",
                        discriminant, ONE_REPEATED_ROOT);
                System.out.printf(Locale.US, "Root: %.2f%n", root);

            } else {
                System.out.printf(Locale.US, "Discriminant: %.2f | Nature: %s%n",
                        discriminant, NO_REAL_ROOTS);
            }
        }
    }
}


