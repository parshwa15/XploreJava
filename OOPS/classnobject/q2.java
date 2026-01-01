//2 Create a class Car with fields brand and price. Assign values using the object.

package OOPS.classnobject;

class car {
    String brand;
    int price;

    void displayCarDetails(){
        System.out.println("The brand of car = "+brand);
        System.out.println("The price of the car = "+price);
    }
}
public class q2 {
    public static void main(String[] args) {
        car c1 = new car();
        c1.brand = "BMW";
        c1.price = 40000000;
        c1.displayCarDetails();

        car c2 = new car();
        c2.brand = "Audi";
        c2.price = 30000000;

        c2.displayCarDetails();
    }
}
