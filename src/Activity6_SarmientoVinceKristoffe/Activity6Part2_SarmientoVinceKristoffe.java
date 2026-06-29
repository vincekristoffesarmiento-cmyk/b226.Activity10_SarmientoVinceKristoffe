
package Activity6_SarmientoVinceKristoffe;

public class Activity6Part2_SarmientoVinceKristoffe {
      public static void main(String[] args) {
        for (int tableNumber = 1; tableNumber <= 10; tableNumber++) {
            System.out.println("Multiplication Table of " + tableNumber);
            
            for (int multiplier = 1; multiplier <= 10; multiplier++) {
                System.out.println(tableNumber + " * " + multiplier + " = " + (tableNumber * multiplier));
            }
            
            System.out.println(); 
        }
    }
}
