package dailypaycalculator;

import java.util.Scanner;
public class DailyPayCalculator {
   
    public static void main (String[] args){
        Scanner scanner = new Scanner (System.in);
        
        System.out.println("Enter hourly wage: ");
        double wage = scanner.nextDouble ();
        System.out.println("Enter hours worked: ");
        double hours = scanner.nextDouble ();
        
        double pay = wage * hours;
        
        System.out.printf("Total daily pay: %.2f%n", pay); 
    }
    
}