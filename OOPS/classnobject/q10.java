//10 Create a class Book with variable title. Print title using object.


package OOPS.classnobject;

class book{
    String title;
    
}
public class q10 {
    public static void main(String[] args) {
        book b1 = new book();
        b1.title = "The Billiniore";
        System.out.println("The titleof  the book = "+b1.title);
    }
}
