/*

3. Terrain Map Saddle-Point Lookout Spotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.
Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
Sample Input


Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output



Saddle Point: 15 at (Row 3, Col 1)

*/

import java.util.Scanner;

public class Q18SaddlePointFinder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] grid = new int[3][3];

        for (int row = 0; row < 3; row++) {
            System.out.print("Enter row " + (row + 1) + " (3 numbers): ");
            for (int col = 0; col < 3; col++) {
                grid[row][col] = scanner.nextInt();
            }
        }

        boolean isSaddlePointFound = false;

        for (int row = 0; row < 3; row++) {
            int rowMinimum = grid[row][0];
            int minimumColumn = 0;

            for (int col = 1; col < 3; col++) {
                if (grid[row][col] < rowMinimum) {
                    rowMinimum = grid[row][col];
                    minimumColumn = col;
                }
            }

            boolean isColumnMaximum = true;

            for (int otherRow = 0; otherRow < 3; otherRow++) {
                if (otherRow != row && grid[otherRow][minimumColumn] >= rowMinimum) {
                    isColumnMaximum = false;
                }
            }

            if (isColumnMaximum) {
                System.out.println("Saddle Point: " + rowMinimum
                        + " at (Row " + (row + 1) + ", Col " + (minimumColumn + 1) + ")");
                isSaddlePointFound = true;
            }
        }

        if (!isSaddlePointFound) {
            System.out.println("Saddle Point: None");
        }

        scanner.close();
    }
}