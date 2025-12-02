
import java.util.Scanner;

//q5 Take two numbers and print their product.

public class q5 {
    public static void main(String[] args) {

        //taking input from user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st no = ");
        int n1 = sc.nextInt();
        System.out.println("Enter 2nd no = ");
        int n2 = sc.nextInt();

        //calculate product of no 
        int product = n1*n2;
        
        //print calculate product 
        System.out.println("The product of nos = "+product);
    }
}
