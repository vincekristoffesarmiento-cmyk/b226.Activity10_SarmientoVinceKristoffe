
package Activity3_SarmientoVinceKristoffe;

public class Output3_SarmientoVinceKristoffe {
    public static void main(String[] args) {
        
        // Output 2
        int age = 20;
        boolean hasValidID = true;

        String accessStatus = ((age >= 18) && hasValidID) ? "Access Granted" : "Access Denied";
        System.out.println(accessStatus);


        // Output 3
        boolean isWeekend = true;
        boolean isHoliday = false;

        String classStatus = (isWeekend || isHoliday) ? "No Classes Today" : "Classes Today";
        System.out.println(classStatus);


        // Output 4
        int score = 85;

        String examResult = (score >= 75) ? "Passed" : "Failed";
        System.out.println(examResult);


        // Output 5
        int num1 = 10;
        int num2 = 25;

        int largerNumber = (num1 > num2) ? num1 : num2;
        System.out.println("The larger number is: " + largerNumber);
    }
    
}
