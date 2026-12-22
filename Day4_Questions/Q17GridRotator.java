/*

2. Grid 90-Degree Clockwise Floor Plan Rotator
Scenario
Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
1. Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
2. Print: Display all 3 rotated rows.
Problem Requirement
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
Sample Input


Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]


*/

import java.util.Scanner;

public class Q17GridRotator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] grid = new int[3][3];

        for (int row = 0; row < 3; row++) {
            System.out.print("Enter row " + (row + 1) + " (3 numbers): ");
            for (int col = 0; col < 3; col++) {
                grid[row][col] = scanner.nextInt();
            }
        }

        System.out.println("Rotated 90 Clockwise:");
        for (int col = 0; col < 3; col++) {
            System.out.println("[" + grid[2][col] + ", " + grid[1][col] + ", " + grid[0][col] + "]");
        }

        scanner.close();
    }
}