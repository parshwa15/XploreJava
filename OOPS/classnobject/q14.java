//14 Create a class Mobile that uses a constructor to set model and price.


class Mobile{
    String model;
    int price;

    Mobile(String model,int price){
        this.model = model;
        this.price = price;
    }

    void displaydetails(){
        System.out.println("The Model of Mobile ="+model);
        System.out.println("The price of mobile = "+price);
    }
}

public class q14 {
    public static void main(String[] args) {
        Mobile m1 = new Mobile("Samsung S21",50000);
        m1.displaydetails();

    }
}
