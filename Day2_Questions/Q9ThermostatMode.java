import java.util.Scanner;

public class Q9ThermostatMode {
    static String getSummerMode(int temp) {
        if (temp > 28) {
            return "High Cool";
        }
        if (temp >= 23) {
            return "Eco Cool";
        }
        return "Fan Only";
    }

    static String getWinterMode(int temp) {
        if (temp < 16) {
            return "High Heat";
        }
        if (temp <= 22) {
            return "Eco Heat";
        }
        return "Fan Only";
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Season (S = Summer, W = Winter): ");
            char season = Character.toUpperCase(scanner.next().charAt(0));

            System.out.print("Room Temp (C): ");
            int temp = scanner.nextInt();

            String seasonName;
            String mode;

            if (season == 'S') {
                seasonName = "Summer";
                mode = getSummerMode(temp);
            }else if  (season == 'W') {
                seasonName = "Winter";
                mode = getWinterMode(temp);
            }else{
                System.out.println("Invalid Season. Enter S or W.");
                return;
            }
            System.out.println("Season:" + seasonName + " | Temp:  " + temp + " C -> Mode: " + mode);
        }
    }
}