
import java.util.Scanner;

//q3 Take one integer and print whether it is positive, negative, or zero.

public class q3 {
    public static void main(String[] args) {
        //taking input 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no =");
        int no = sc.nextInt();

        //check no
        if(no>0){
            System.out.println("The no is possitive");
        }
        else if(no == 0){
            System.out.println("The no is zero");
        }
        else{
            System.out.println("The no is negative");
        }
    }    
}
