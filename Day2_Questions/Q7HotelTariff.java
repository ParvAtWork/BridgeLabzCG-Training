import java.util.Locale;
import java.util.Scanner;

public class Q7HotelTariff {

    private static final double STANDARD_RATE = 2500.0;
    private static final double DELUXE_RATE = 4000.0;
    private static final double SUITE_RATE = 7000.0;

    private static final double PEAK_SEASON_UPLIFT = 0.25;
    private static final double WEEKEND_FEE_PER_NIGHT = 500.0;
    private static final double BREAKFAST_FEE_PER_NIGHT = 350.0;

    public static double getBaseRate(char roomType) {
        switch (roomType) {
            case 'S':
                return STANDARD_RATE;
            case 'D':
                return DELUXE_RATE;
            case 'U':
                return SUITE_RATE;
            default:
                return -1;
        }
    }

    public static double calculateNightlyRate(double baseRate, boolean isPeakSeason,
                                              boolean isWeekend, boolean hasBreakfast) {
        double nightlyRate = baseRate;

        if (isPeakSeason) {
            nightlyRate += baseRate * PEAK_SEASON_UPLIFT;
        }
        if (isWeekend) {
            nightlyRate += WEEKEND_FEE_PER_NIGHT;
        }
        if (hasBreakfast) {
            nightlyRate += BREAKFAST_FEE_PER_NIGHT;
        }
        return nightlyRate;
    }

    private static boolean readYesNo(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.next().trim().toUpperCase().startsWith("Y");
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Room type (S = Standard, D = Deluxe, U = Suite): ");
            char roomType = Character.toUpperCase(scanner.next().charAt(0));

            double baseRate = getBaseRate(roomType);
            if (baseRate < 0) {
                System.out.println("Invalid room type. Enter S, D or U.");
                return;
            }

            System.out.print("Number of nights: ");
            int nights = scanner.nextInt();
            if (nights <= 0) {
                System.out.println("Invalid input: nights must be at least 1.");
                return;
            }

            boolean isPeakSeason = readYesNo(scanner, "Peak season (Yes/No): ");
            boolean isWeekend = readYesNo(scanner, "Weekend (Yes/No): ");
            boolean hasBreakfast = readYesNo(scanner, "Breakfast (Yes/No): ");

            double nightlyRate = calculateNightlyRate(baseRate, isPeakSeason, isWeekend, hasBreakfast);
            double totalBill = nightlyRate * nights;

            System.out.printf(Locale.US, "Nightly Rate : Rs %.2f%n", nightlyRate);
            System.out.printf(Locale.US, "%d-Night Total: Rs %.2f%n", nights, totalBill);
        }
    }
}