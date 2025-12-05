//q9 Take a number and print whether it is even or odd.

import java.util.Scanner;

public class q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no = ");
        int n = sc.nextInt();

        //check no is even or odd
        if(n%2==0){
            System.out.println("The no is even");
        }
        else{
            System.out.println("The no is odd");
        }
    }
}
