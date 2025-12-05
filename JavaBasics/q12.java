
import java.util.Scanner;

// q12 Take two numbers and swap them without using a third variable.
public class q12 {
    public static void main(String[] args) {
        //taking two nos as input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st = ");
        int n1 = sc.nextInt();

        System.out.println("Enter 2nd no=");
        int n2 = sc.nextInt();

        System.out.println("Before swapping");
        System.out.println("1st no = "+n1); // n1 = 10 
        System.out.println("2nd no = "+n2); // n2 = 20

        n1=n1+n2; // 30
        n2=n1-n2; // 10
        n1=n1-n2; // 20

        System.out.println("The 1st no = "+n1);
        System.out.println("The 2nd no = "+n2);

        sc.close();
    }
}
