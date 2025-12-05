
import java.util.Scanner;

// q16 Input an integer and check if it is a leap year.

public class q16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter year = ");
        int year  = sc.nextInt();

        if((year % 400 == 0)|| (year % 4 == 0 && year % 100 != 0)){
            System.out.println("The year is leep year");
        }
        else{
            System.out.println("The year is not leep year");
        }
    }
}
