
import java.util.Scanner;

//q6 Take radius from user and print the area of a circle.

public class q6 {
    public static void main(String[] args) {
        // formula for area calculation is pi*r*r
        double pi = 3.14; //value of pi is 3.14

        // taking radius from user
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextInt();

        // calculate area
        double area = pi*radius*radius;
        

        

    }    
}
