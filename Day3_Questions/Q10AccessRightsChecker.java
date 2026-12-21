import java.util.Scanner;

public class Q10AccessRightsChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Permission Code: ");
        int permissionCode = scanner.nextInt();

        if (permissionCode < 0 || permissionCode >  7) {
            System.out.println("Invalid permission code. Enter a value between 0 to 7.");
        }else{
            String viewAccess = "No";
            String editAccess = "No";
            String deleteAccess = "No";

            int remaining = permissionCode;

            if (remaining >= 4) {
                deleteAccess= "Yes";
                remaining = remaining - 4;
            }
            if (remaining >= 2) {
                editAccess= "Yes";
                remaining = remaining - 2;
            }
            if (remaining >= 1) {
                viewAccess= "Yes";
            }
            System.out.print("Code " + permissionCode + " -> ");
            System.out.print("View: " + viewAccess + " | ");
            System.out.print("Edit: " + editAccess + " | ");
            System.out.println("Delete: " + deleteAccess);
        }
        scanner.close();
    }
}