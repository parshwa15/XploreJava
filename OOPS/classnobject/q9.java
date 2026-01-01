package OOPS.classnobject;

//9 Create a class Rectangle with length, width and a method to find perimeter.

import java.util.Scanner;


class Rectangle{
    int length;
    int width;
    int perimeter;

    void Calculate(){
        perimeter = 2*(length+width);
    }
    void displayPerimeter(){
        System.out.println("The perimeter of rectangle = "+perimeter);
    }

}
public class q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle r1 = new Rectangle();

        System.out.println("Enter  length of rectangle = ");
        r1.length = sc.nextInt();

        System.out.println("Enter  width of rectangle = ");
        r1.width = sc.nextInt();

        r1.Calculate();
        r1.displayPerimeter();

    }
}
