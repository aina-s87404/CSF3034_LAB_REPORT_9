/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg9;

/**
 *
 * @author User
 */

import java.util.Scanner;

public class ACT3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of lines: ");
        int n = input.nextInt();

        // Call the method and pass n as the parameter
        displayPatterns(n);

        input.close();
    }

    // Method with parameter (int n) and no returning value (void)
    public static void displayPatterns(int n) {
        // Pattern I
        System.out.println("\nPattern I:");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

        // Pattern II
        System.out.println("\nPattern II:");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

        // Pattern III
        System.out.println("\nPattern III:");
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= n - row; space++) {
                System.out.print("  ");
            }
            for (int col = row; col >= 1; col--) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

        // Pattern IV
        System.out.println("\nPattern IV:");
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space < row; space++) {
                System.out.print("  ");
            }
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
    

