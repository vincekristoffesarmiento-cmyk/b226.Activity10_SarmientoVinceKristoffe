
package Activity3_SarmientoVinceKristoffe;

public class Output3_SarmientoVinceKristoffe {
    public static void main(String[] args) {
        
        // --- 2. Logical AND Operator (&&) ---
        int age = 20;
        boolean hasValidID = true;

        // Using ternary to choose the exact output string based on the condition
        String accessStatus = ((age >= 18) && hasValidID) ? "Access Granted" : "Access Denied";
        System.out.println(accessStatus);


        // --- 3. Logical OR Operator (||) ---
        boolean isWeekend = true;
        boolean isHoliday = false;

        // Using ternary to choose the text output if the condition is met
        String classStatus = (isWeekend || isHoliday) ? "No Classes Today" : "Classes Today";
        System.out.println(classStatus);


        // --- 4. Use the ternary operator (? :) for Pass/Fail ---
        int score = 85;

        // Condition: 75 and above = Passed, Below 75 = Failed
        String examResult = (score >= 75) ? "Passed" : "Failed";
        System.out.println(examResult);


        // --- 5. Use the ternary operator (? :) for Larger Number ---
        int num1 = 10;
        int num2 = 25;

        // Condition: Determine the larger number
        int largerNumber = (num1 > num2) ? num1 : num2;
        System.out.println("The larger number is: " + largerNumber);
    }
    
}
