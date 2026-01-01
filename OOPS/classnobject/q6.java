package OOPS.classnobject;

// 6 Write a class Calculator with methods add(), subtract().

class Calculator{
    int n1;
    int n2;
    int sum;
    int sub;

    void add(){
        sum = n1+n2;
    }

    void subtract(){
        sub = n1-n2;
    }
    void displayDetails(){
        System.out.println("the sum ="+sum);
        System.out.println("the sub ="+sub);
    }


}
public class q6 {
    public static void main(String[] args) {
        Calculator pr = new Calculator();
        pr.n1=30;
        pr.n2=40;
        pr.add();
        pr.subtract();
        pr.displayDetails();
    }
}
