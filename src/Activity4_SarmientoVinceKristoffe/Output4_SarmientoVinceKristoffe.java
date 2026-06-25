
package Activity4_SarmientoVinceKristoffe;
import java.util.Scanner;
public class Output4_SarmientoVinceKristoffe {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String choiceResult;

        System.out.println("=== Main Menu ===");
        System.out.println("1. Start Game");
        System.out.println("2. Load Game");
        System.out.println("3. Settings");
        System.out.println("4. Exit");
        System.out.print("Enter your choice (1-4): ");
        
    
        int choice = input.nextInt();
        System.out.println(); 
        
        
        if (choice == 1) {
            choiceResult = "You selected Option 1: Start Game";
        } else if (choice == 2) {
            choiceResult = "You selected Option 2: Load Game";
        } else if (choice == 3) {
            choiceResult = "You selected Option 3: Settings";
        } else if (choice == 4) {
            choiceResult = "You selected Option 4: Exit";
        } else {
            choiceResult = "Invalid choice. Please try again.";
        }
  
        System.out.println(choiceResult);
    }
}
