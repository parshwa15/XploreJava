//q24 Input the price and GST%, then calculate final bill amount.

import java.util.Scanner;

public class q24 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
    
        float gst = 18/100f;
        float total;
        

        System.out.println("Enter final bill amount = ");
        float price = sc.nextFloat();

        float adgst = price*gst;
        total = adgst + price;


        System.out.println("After adding gst = "+total);
    }
}
