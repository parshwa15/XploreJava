
import java.util.Scanner;

//Take two numbers and print their sum.

public class q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st no = ");
        int no1 = sc.nextInt();
        System.out.println("Enter 2nd no ");
        int no2 = sc.nextInt();

        int sum = no1 + no2;
        System.out.println("The sum of two no = "+sum);
    }
}
