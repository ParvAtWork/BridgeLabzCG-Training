/*

1. Spiral Clockwise 3x3 Warehouse Shelf Walk
Scenario
Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.
Problem Requirement
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
Sample Input


3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]

 */

import java.util.Scanner;

public class Q16SpiralShelfWalk {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] grid = new int[3][3];

        for (int row = 0; row < 3; row++) {
            System.out.print("Enter row " + (row + 1) + " (3 numbers): ");
            for (int col = 0; col < 3; col++) {
                grid[row][col] = scanner.nextInt();
            }
        }

        int[] spiralOrder = new int[9];
        int visitedCount = 0;

        int top = 0;
        int bottom = 2;
        int left = 0;
        int right = 2;

        for (int col = left; col <= right; col++) {
            spiralOrder[visitedCount] = grid[top][col];
            visitedCount++;
        }
        top++;

        for (int row = top; row <= bottom; row++) {
            spiralOrder[visitedCount] = grid[row][right];
            visitedCount++;
        }
        right--;

        for (int col = right; col >= left; col--) {
            spiralOrder[visitedCount] = grid[bottom][col];
            visitedCount++;
        }
        bottom--;

        for (int row = bottom; row >= top; row--) {
            spiralOrder[visitedCount] = grid[row][left];
            visitedCount++;
        }
        left++;

        spiralOrder[visitedCount] = grid[top][left];

        System.out.print("Spiral Order: [");
        for (int i = 0; i < 9; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(spiralOrder[i]);
        }
        System.out.println("]");

        scanner.close();
    }
}