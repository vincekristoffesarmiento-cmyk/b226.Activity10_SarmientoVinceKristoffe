package Activity5;

public class SarmientoVinceKristoffe {
    
    public static void main(String[] args){
        
       //Activity5.1
       System.out.println("Activity 5.1");
       int sum = 0;
        
       for (int i = 1; i<=5; i++ ){
           sum = sum + i;
           System.out.println("i = " + i + ", sum = " + sum); //+=0
        }
       System.out.println("Final Sum: "+sum);
    
       //Activity5.2
       System.out.println();
       System.out.println("Activity 5.2");
       int product = 1;
        
       for (int i = 1; i<=5; i++ ){
           product = product * i;
           System.out.println("i = " + i + ", product = " + product); //+=0
        }
       System.out.println("Final Product: "+product);
       
       //Activity5.3
       int sum3 = 0;
        long product3 = 1;

        // Simple loop to calculate totals only
        for (int i = 1; i <= 46; i++) {
            if (i % 5 == 1) {
                sum3 += i;
                product3 *= i;
            }
        }

        // Print the exact requested text layouts simply
        System.out.println("Sum: 1 + 6 + 11 + 16 + 21 + 26 + 31 + 36 + 41 + 46 = " + sum3);
        System.out.println("Product: 1 * 6 * 11 * 16 * 21 * 26 * 31 * 36 * 41 * 46 = " + product3);
    }
    
    
    
    
    
    
    
    
    
    
    
    }

