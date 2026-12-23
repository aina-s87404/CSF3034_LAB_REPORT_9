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
public class ACT4 {
    public static void main (String[]args){
        double[] scores = read_Input();
        char[] grades = identify_Grade(scores);
        double average = calculate_Average(scores);

        System.out.println();
        for (int i = 0; i < 5; i++) {
            System.out.printf("Subject %d: Score = %.2f, Grade = %c%n",
                    (i + 1), scores[i], grades[i]);
        }

        System.out.printf("Average Score: %.2f%n", average);
    }

    public static double[] read_Input() {
        Scanner input = new Scanner(System.in);
        double[] scores = new double[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter score for subject " + (i + 1) + ": ");
            scores[i] = input.nextDouble();
        }

        return scores;
    }

    public static char[] identify_Grade(double[] scores) {
        char[] grades = new char[scores.length];

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 80) {
                grades[i] = 'A';
            } else if (scores[i] >= 70 && scores[i] <= 79) {
                grades[i] = 'B';
            } else if (scores[i] >= 50 && scores[i] <= 69) {
                grades[i] = 'C';
            } else if (scores[i] >= 40 && scores[i] <= 49) {
                grades[i] = 'D';
            } else {
                grades[i] = 'F';
            }
        }

        return grades;
    }

    public static double calculate_Average(double[] scores) {
        double sum = 0;

        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }

        return sum / 5;
    }
}
 
    
    

