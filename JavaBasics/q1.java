
import java.util.Scanner;

//Take two numbers and print their sum.

public class q1 {
    public static void main(String[] args) {
        //take input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st no = ");
        int no1 = sc.nextInt();
        System.out.println("Enter 2nd no ");
        int no2 = sc.nextInt();

        //formula to add no
        int sum = no1 + no2;

        //print sum
        System.out.println("The sum of two no = "+sum);

        sc.close();
    }
}
