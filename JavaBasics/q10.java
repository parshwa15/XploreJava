
import java.util.Scanner;

// q10 Take a character and print its ASCII value.
public class q10 {
    public static void main(String[] args) {
        ///taking char as input 
        Scanner sc = new  Scanner(System.in);
        System.out.println("Enter chatacter =");
        char ch = sc.next().charAt(0);

        int ascci = (int)ch;
        System.out.println("Ascii value = "+ascci);
        
        sc.close();



    }
}
