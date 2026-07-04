
package Activity10_SarmientoVinceKristoffe;
import java.util.Scanner;

public class Activity10_SarmientoVinceKristoffe {
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("================================");
        System.out.println("      Math.pow() Example");
        System.out.println("================================");

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        int largest = Math.max(num1, num2);
        
        System.out.println("The larger number is: " + largest);

    }
}
