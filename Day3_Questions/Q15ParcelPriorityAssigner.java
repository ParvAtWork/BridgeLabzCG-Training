/*
15. Parcel Delivery Priority Lane Score Assigner
Scenario
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
Problem Requirement
Sum conditional priority points for a shipment and assign its urgency tier.
Sample Input


Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
Sample Output



Priority Score: 90 | Tier: Tier-1 Urgent

 */

import java.util.Scanner;

public class Q15ParcelPriorityAssigner{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Fragile (Yes/No): ");
        String fragileAnswer = scanner.next();
        System.out.print("Perishable (Yes/No): ");
        String perishableAnswer = scanner.next();
        System.out.print("Express (Yes/No): ");
        String expressAnswer = scanner.next();
        System.out.print("Distance (km): ");
        double distanceInKm = scanner.nextDouble();

        boolean isFragileValid = fragileAnswer.equalsIgnoreCase("Yes") || fragileAnswer.equalsIgnoreCase("No");
        boolean isPerishableValid = perishableAnswer.equalsIgnoreCase("Yes") || perishableAnswer.equalsIgnoreCase("No");
        boolean isExpressValid = expressAnswer.equalsIgnoreCase("Yes") || expressAnswer.equalsIgnoreCase("No");

        if (!isFragileValid || !isPerishableValid || !isExpressValid || distanceInKm < 0) {
            System.out.println("Invalid input. Answer Yes or No and enter distance of 0 or more.");
        } else {
            int priorityScore = 0;

            if(fragileAnswer.equalsIgnoreCase("Yes")){
                priorityScore = priorityScore + 40;
            }
            if(perishableAnswer.equalsIgnoreCase("Yes")){
                priorityScore = priorityScore + 50;
            }
            if(expressAnswer.equalsIgnoreCase("Yes")){
                priorityScore = priorityScore + 30;
            }
            if(distanceInKm < 200){
                priorityScore = priorityScore + 20;
            }
            String tier;
            if(priorityScore >= 80){
                tier = "Tier-1 Urgent";
            }else if(priorityScore >= 40){
                tier = "Tier-2 Fast";
            }else{
                tier = "Tier-3 Standard";
            }
            System.out.println("Priority Score:" + priorityScore + " | Tier: " + tier);
        }
        scanner.close();
    }
}