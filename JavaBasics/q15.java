
import java.util.Scanner;

//q15 Input a number and check if it is divisible by both 3 and 5.

public class q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no = ");
        int no = sc.nextInt();

        if(no%3==0 && no%5==0){
            System.out.println("The  no is divisible by 3  and 5");
        }
        else{
            System.out.println("the no is not divisible by 3 and 5");
        }
    }
}
