// q21 Input two numbers and print the result of all arithmetic operations (+, −, ×, ÷, %).

import java.util.Scanner;

public class q21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 nos =");
        int no1 = sc.nextInt();
        int no2 = sc.nextInt();
        
        int add = no1 + no2;
        int sub = no1 - no2;
        int mult = no1 * no2;
        int div = no1 / no2;
        int mod = no1 % no2;

        System.out.println("The addition is = "+add);
        System.out.println("The Substraction is = "+sub);
        System.out.println("The multiplication is = "+mult);
        System.out.println("The div is = "+div);
        System.out.println("The mod is = "+mod);

        sc.close();

        
    }
}
