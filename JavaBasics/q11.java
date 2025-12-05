
import java.util.Scanner;

//q11 Take a 3-digit number and print the sum of its digits.

public class q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 3 diggit no = ");
        int no = sc.nextInt();

        int d1 = no%10;
        int d2 = (no/10)%10;
        int d3 = no%100;;

        int sum = d1+d2+d3;
        System.out.println("he sum of 3 digit no ="+sum );
    }
}
