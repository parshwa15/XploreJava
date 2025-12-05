
import java.util.Scanner;

//q17 Take side length and print area of square, rectangle, or triangle based on user choice.
public class q17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("1.Square");
        System.out.println("2.Rectangle");
        System.out.println("3.Triangle");

        System.out.println("Enter Your choice = ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter side to calculate area of square = ");
                int side = sc.nextInt();
                int area = side*side;
                System.out.println("The area of square is = "+area);
                break;

            case 2:
                System.out.println("Enter length and breadth to calculate the area of rectangle = ");
                int length = sc.nextInt();
                int breadth = sc.nextInt();
                int Rearea = length * breadth;
                System.out.println("The area of rectangle is = "+Rearea);
                break;
            
            case 3:
                System.out.println("Enter base and height to calculate the area  of triangle");
                int base = sc.nextInt();
                int height = sc.nextInt();
                float Trianglearea = 0.5f*base*height; 
                System.out.println("the area of triangle = "+Trianglearea);
                break;
            default:
                throw new AssertionError();
        }

    }
}
