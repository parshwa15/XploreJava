
import java.util.Scanner;

//q23 Take an integer and print the next and previous numbers without using + or – (use ++ or --).
public class q23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no=");
        int no = sc.nextInt();

        int next = no;
        next++;
        System.out.println("The no after ++="+next);

        int prev = no;
        prev--;
        System.out.println("The no after -- = "+prev);

    }
}
