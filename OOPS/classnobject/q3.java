//3 Make a class Circle with radius and calculate area using a method.

package OOPS.classnobject;

class circle{
    float radius;
    float area;
    float pi = 3.14f;

    void calculateArea(){
        area = pi*radius*radius;
    }
    void printArea(){
        System.out.println("The area of circle = "+area);
    }
}

public class q3 {
    public static void main(String[] args) {
        circle c1 = new circle();
        c1.radius=30.45f;
        c1.calculateArea();
        c1.printArea();
    }
}
