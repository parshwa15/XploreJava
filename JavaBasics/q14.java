
import java.util.Scanner;

// q14 Input a number and print the square and cube.
public class q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter  a no = ");
        int no = sc.nextInt();

        int cube = no*no*no;
        int square = no*no;
        
        System.out.println("The  cube of no is ="+cube);
        System.out.println("The square of no is ="+square);

        sc.close();
    }
}
