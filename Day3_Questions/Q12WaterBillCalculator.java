/*
12. Water Supply Meter Tiered Commercial Bill
Scenario
CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42. Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.
Calculate the bill for a restaurant consuming 65 kL for the current month.
1. Progressive Slabs: First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.
2. Rebate / Levy: Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.
Problem Requirement
Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.
Sample Input


Usage: 65 kL
Sample Output



Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40
 */

import java.util.Scanner;

public class Q12WaterBillCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Usage (KL): ");
        double usageInKl = scanner.nextDouble();

        if (usageInKl < 0) {
            System.out.println("Invalid Usage.Enter a value of 0 or more.");
        }else{
            double usageCharge;

            if(usageInKl <= 20) {
                usageCharge = usageInKl * 15;
            }else if (usageInKl <= 50) {
                usageCharge = (20 * 15) + ((usageInKl - 20) * 28);
            }else {
                usageCharge = (20 * 15) + (30 * 28) + ((usageInKl - 50) * 42);
            }
            double rebate = 0;
            if(usageInKl < 15) {
                rebate = 100;
            }
            double levy = 0;
            if(usageInKl > 60) {
                levy = usageCharge * 0.12;
            }
            double totalBill = usageCharge + levy - rebate;

            System.out.printf("Usage Charge: Rs %.2f | " , usageCharge);
            System.out.printf("Levy (12%%): Rs %.2f | " , levy);
            System.out.printf("Total Bill: Rs %.2f | " , totalBill);

            if(rebate > 0) {
                System.out.printf("Conservation Rebate Applied: Rs %.2f%n" , rebate);
            }
        }
        scanner.close();
    }
}