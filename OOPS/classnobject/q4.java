//4 Create a class Laptop with 3 attributes. Print them inside main().

package OOPS.classnobject;

class Laptop{
    String brand;
    int price;
    String processor;
}

public class q4 {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        l1.brand = "HP";
        l1.price = 3000;
        l1.processor = "i3";

        System.out.println("The brand = "+l1.brand);
        System.out.println("The price = "+l1.price);
        System.out.println("The processor = "+l1.processor);
    }
}
