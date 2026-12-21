import java.util.Scanner;

public class Q13ExactChangeBreakdown {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Paid (Rs): ");
        int paidAmount = scanner.nextInt();
        System.out.print("Ticket Fare (Rs): ");
        int ticketFare = scanner.nextInt();

        if (ticketFare < 0 || paidAmount < ticketFare) {
            System.out.println("Invalid input. Paid amount must be at least the ticket fare.");
        } else {
            int changeOwed = paidAmount - ticketFare;
            int remainingAmount = changeOwed;

            int noteCount500 = remainingAmount / 500;
            remainingAmount = remainingAmount % 500;

            int noteCount200 = remainingAmount / 200;
            remainingAmount = remainingAmount % 200;

            int noteCount100 = remainingAmount / 100;
            remainingAmount = remainingAmount % 100;

            int noteCount50 = remainingAmount / 50;
            remainingAmount = remainingAmount % 50;

            int noteCount20 = remainingAmount / 20;
            remainingAmount = remainingAmount % 20;

            int noteCount10 = remainingAmount / 10;
            remainingAmount = remainingAmount % 10;

            int coinCount5 = remainingAmount / 5;
            remainingAmount = remainingAmount % 5;

            int coinCount2 = remainingAmount / 2;
            remainingAmount = remainingAmount % 2;

            int coinCount1 = remainingAmount;

            System.out.println("Change Owed: Rs " + changeOwed);

            if (changeOwed == 0) {
                System.out.println("No change to return.");
            } else {
                String separator = "";

                if (noteCount500 > 0) {
                    System.out.print(separator + "500x" + noteCount500);
                    separator = " | ";
                }
                if (noteCount200 > 0) {
                    System.out.print(separator + "200x" + noteCount200);
                    separator = " | ";
                }
                if (noteCount100 > 0) {
                    System.out.print(separator + "100x" + noteCount100);
                    separator = " | ";
                }
                if (noteCount50 > 0) {
                    System.out.print(separator + "50x" + noteCount50);
                    separator = " | ";
                }
                if (noteCount20 > 0) {
                    System.out.print(separator + "20x" + noteCount20);
                    separator = " | ";
                }
                if (noteCount10 > 0) {
                    System.out.print(separator + "10x" + noteCount10);
                    separator = " | ";
                }
                if (coinCount5 > 0) {
                    System.out.print(separator + "5x" + coinCount5);
                    separator = " | ";
                }
                if (coinCount2 > 0) {
                    System.out.print(separator + "2x" + coinCount2);
                    separator = " | ";
                }
                if (coinCount1 > 0) {
                    System.out.print(separator + "1x" + coinCount1);
                }
                System.out.println();
            }
        }

        scanner.close();
    }
}