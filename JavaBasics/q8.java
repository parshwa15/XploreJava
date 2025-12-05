
import java.util.Scanner;

//q8 Input marks of 3 subjects and print the average.

public class q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of subject");
        System.out.println("Subject 1 = ");
        int s1 = sc.nextInt();
        System.out.println("Subject 2 = ");
        int s2 = sc.nextInt();
        System.out.println("Subject 3 = ");
        int s3 = sc.nextInt();

        //formula for calculating avg
        int avg = (s1+s2+s3)/3;

        //print the avg 
        System.out.println("The average of subject = "+avg);

    }
    
}
