//q25 Take a 5-digit number and check if it is a palindrome (no loops).

import java.util.Scanner;

public class q25 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter 5 digit no = ");
        int no = sc.nextInt();

        if(no<10000 || no>99999){
            System.out.println("Eroor please enter 5 digit no");
            return;
        }
        int tmp = no;
        int d1 = tmp%10;
        tmp = tmp/10;
        int d2 = tmp%10;
        tmp = tmp/10;
        int d3 = tmp %10;
        tmp = tmp/10;
        int d4 = tmp%10;
        tmp = tmp/10;
        int d5 = tmp%10;
        int rev = (d1*10000)+(d2*1000)+(d3*100)+(d4*10)+d5;

        System.out.println("Original no = "+no);
        System.out.println("Reveresed no ="+rev);
        if(no==rev){
            System.out.println("The no if palindrome");
        }
        else{
            System.out.println("The no is not palindrome");
        }
    }
}
