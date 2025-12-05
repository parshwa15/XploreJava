
import java.util.Scanner;

//q2 Take the user’s name and age, then print: "Hello <name>, you are <age> years old."

public class q2 {
    public static void main(String[] args) {
        //taking input
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name = ");
        String name = sc.next();

        System.out.println("Enter the age = ");
        int age = sc.nextInt();

        //printing message
        System.out.println("Hello "+name+",You are "+age+" Years old");
        
    }
}
