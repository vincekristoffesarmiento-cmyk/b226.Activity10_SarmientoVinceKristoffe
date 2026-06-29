package Activity6_SarmientoVinceKristoffe;

import java.util.Scanner;
public class Activity6_SarmientoVinceKristoffe {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the multiplication table you want to display: ");
        int multiplication = input.nextInt();
        
        System.out.println("\nMultiplication Table of " + multiplication);
        
        for (int i = 1; i <= 10; i++) {
            System.out.println(multiplication + " * " + i + " = " + (multiplication * i));
        }
        
        input.close();
     
     }
    
}
