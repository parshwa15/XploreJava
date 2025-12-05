
import java.util.Scanner;

// q7 Take temperature in Celsius and convert it to Fahrenheit.

public class q7 {
    public static void main(String[] args) {
        // take temp in celsius from user 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the tempreture in celsius = ");
        double celsius = sc.nextDouble();

        //formula for convert celsius to fahrenheit
        double fahrenheit = (celsius*9/5)+32;
        
        // print temp in fahrenheit
        System.out.println("The tempreture in fahrenheit = "+fahrenheit);
        

    }    
}
