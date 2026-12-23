/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.pkg9;

/**
 *
 * @author User
 */
public class ACT2 {
    public static void main (String[]args){
        //call the method
        calculate_kilometre();
    }
    public static void calculate_kilometre(){
        int MPH=60;
        while(MPH<=130){
            double KMPH=MPH/0.6214;
            System.out.println("MPH: "+MPH+ "KMPH: "+KMPH);
            MPH=MPH+10;
        }
    }
    
}
