import java.util.Scanner;

public class Q8RectangleOverlap {

    static int calculateOverlapArea(int x1, int y1, int x2, int y2,
                                    int x3, int y3, int x4, int y4) {
        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);
        return (width > 0 && height > 0) ? width * height : 0;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Zone 1 bottom-left (x1 y1): ");
            int x1 = scanner.nextInt();
            int y1 = scanner.nextInt();

            System.out.print("Zone 1 top-right (x2 y2): ");
            int x2 = scanner.nextInt();
            int y2 = scanner.nextInt();

            System.out.print("Zone 2 bottom-left (x3 y3): ");
            int x3 = scanner.nextInt();
            int y3 = scanner.nextInt();

            System.out.print("Zone 2 top-right (x4 y4): ");
            int x4 = scanner.nextInt();
            int y4 = scanner.nextInt();

            if (x1 >= x2 || y1 >= y2 || x3 >= x4 || y3 >= y4) {
                System.out.println("Invalid input: bottom-left must be below and left of top-right.");
                return;
            }

            int area = calculateOverlapArea(x1, y1, x2, y2, x3, y3, x4, y4);
            String overlaps = area > 0 ? "Yes" : "No";

            System.out.println("Zones Overlap: " + overlaps + " | Overlap Area: " + area + " sq.m");
        }
    }
}