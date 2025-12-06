//Input an amount and check if user can buy a product costing ₹250

import java.util.Scanner;

public class q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount = ");
        int cost = sc.nextInt();

        if(cost>=250){
            System.out.println("Eligible to buy product");
        }
        else{
            System.out.println("Not eligible to buy product");
        }

        sc.close();
    }
}
