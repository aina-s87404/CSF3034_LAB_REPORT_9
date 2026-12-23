/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab.pkg9;

/**
 *
 * @author User
 */
import java.util.Arrays;
public class ACT1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Pre-initialized array of sales values
        double[] sales={20000.30,15008.90, 12584.10, 87543.00, 28791.30};
        
        //Display table header
        System.out.printf("%-12s %-12s %-12s %-15s %-12s%n",
                "SALES", "CEIL", "FLOOR", "SQUARE ROOT", "RADIAN");
        System.out.println("-----------------------------------------------------------------");
        
        double maxSales = sales[0];
        
        //loop
        for (int i=0; i<sales.length; i++){
        double ceilVal= Math.ceil(sales[i]);
        double floorVal= Math.floor(sales[i]);
        double sqrtVal= Math.sqrt(sales[i]);
        double radVal= Math.toRadians(sales[i]);
        
        // Display formatted row
            System.out.printf("%-12.2f %-12.2f %-12.2f %-15.2f %-12.2f%n",
                    sales[i], ceilVal, floorVal, sqrtVal, radVal);

            // Identify the maximum value using Math.max
            maxSales = Math.max(maxSales, sales[i]);
        }
        System.out.println("Maximum Value: " +maxSales);
        System.out.println("List of Array: " + Arrays.toString(sales));
        
        
        
    }
    }
    
    

