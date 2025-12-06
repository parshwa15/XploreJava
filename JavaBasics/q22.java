// q22 Build a tiny calculator using only if-else and arithmetic operators.

import java.util.Scanner;

public class q22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 nos = ");
        System.out.print("No 1 = ");
        int n1 = sc.nextInt();
        System.out.println("No 2 = ");
        int n2 = sc.nextInt();

        // choose option
        
        System.out.println("1.Addition");
        System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");

        System.out.println("Choose option to perform the activity = ");
        int option = sc.nextInt();

        if(option==1){
            int sum = n1+n2;
            System.out.println("Sum="+sum);
        }
        else if(option==2){
            int sub = n1-n2;
            System.out.print("Sub = "+sub);
        }
        else if(option==3){
            int mult = n1*n2;
            System.out.println("Mult="+mult);
        }
        else if(option==4){
            int div = n1/n2;
            System.out.println("Div="+div);
        }
        else{
            System.out.println("Enter valid option");
        }

        sc.close();

        
    }
}
