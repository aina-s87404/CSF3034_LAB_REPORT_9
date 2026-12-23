/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg9;

/**
 *
 * @author User
 */
public class ACT5 {
   

    public static void main(String[] args) {
        // Print table header
        System.out.printf("%-18s %-12s %-18s %-20s %-18s%n",
                "Taxable Income", "Single", "Married Joint",
                "Married Separate", "Head of a House");
        System.out.println("------------------------------------------------------------------------------------");

        // Loop from RM50,000 to RM60,000 in intervals of RM50
        for (int income = 50000; income <= 60000; income += 50) {
            System.out.printf("%-18d %-12d %-18d %-20d %-18d%n",
                    income,
                    computeTax(0, income),
                    computeTax(1, income),
                    computeTax(2, income),
                    computeTax(3, income));
        }
    }

    /**
     * Computes tax based on filing status and taxable income.
     * Status codes:
     *   0 = Single (17%)
     *   1 = Married Joint (15%)
     *   2 = Married Separate (18%)
     *   3 = Head of a House (16%)
     */
    public static long computeTax(int status, double taxableIncome) {
        double rate = 0.0;

        switch (status) {
            case 0:
                rate = 17.0 / 100;
                break;
            case 1:
                rate = 15.0 / 100;
                break;
            case 2:
                rate = 18.0 / 100;
                break;
            case 3:
                rate = 16.0 / 100;
                break;
            default:
                System.out.println("Invalid status");
                System.exit(1);
        }

        return Math.round(rate * taxableIncome);
    }
}


