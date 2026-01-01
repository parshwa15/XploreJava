//16 Create a class Vehicle with a method to display details. Call it from main.

class Vehicle{
    String company;
    int price;

    Vehicle(String company,int price){
        this.company = company;
        this.price = price;
    }

    void displayinfo(){
        System.out.println("The company = "+this.company);
        System.out.println("The price = "+this.price);
    }
}

public class q16 {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("BMW", 10000);
        v1.displayinfo();
    }
}
