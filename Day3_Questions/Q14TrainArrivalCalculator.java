/*14. Train Arrival 24-Hour Time Addition With Day Wrap
Scenario
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
1. Convert to Total Minutes: (hour * 60 + minute) + duration.
2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
Problem Requirement
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
Sample Input


Departure: 22:45 | Travel Duration: 195 minutes
Sample Output
*/

import java.util.Scanner;

public class Q14TrainArrivalCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Departure Hour (0-23): ");
        int departureHour = scanner.nextInt();
        System.out.print("Departure Minute (0-59): ");
        int departureMinute = scanner.nextInt();
        System.out.print("Travel Duration (minutes): ");
        int travelDuration = scanner.nextInt();

        if (departureHour < 0 || departureHour > 23
                || departureMinute < 0 || departureMinute > 59
                || travelDuration < 0) {
            System.out.println("Invalid input. Hour must be 0-23, minute 0-59 and duration 0 or more.");
        } else {
            int totalMinutes = (departureHour * 60 + departureMinute) + travelDuration;
            int daysAhead = totalMinutes / 1440;
            int remainingMinutes = totalMinutes % 1440;
            int arrivalHour = remainingMinutes / 60;
            int arrivalMinute = remainingMinutes % 60;

            String dayNote;
            if (daysAhead == 0) {
                dayNote = "same day";
            } else if (daysAhead == 1) {
                dayNote = "+1 day";
            } else {
                dayNote = "+" + daysAhead + " days";
            }

            System.out.printf("Arrival Time: %02d:%02d (%s)%n", arrivalHour, arrivalMinute, dayNote);
        }

        scanner.close();
    }
}