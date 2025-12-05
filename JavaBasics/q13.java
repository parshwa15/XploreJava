
import java.util.Scanner;

// q13 Input salary and print final salary including 18% bonus.

public class q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  Salary");
        int salary = sc.nextInt();

        int bonus = salary+(salary*18)/100;
        System.out.println("The salary after adding bonus is ="+bonus);
        sc.close();
    }
}
