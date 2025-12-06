package OOPS.classnobject;

class pen{

    String color;
    String type;

    void write(){
        System.out.println("Pen is writing");
    }

    void printclor(){
        System.out.println(this.color);
    }
}

public class p1 {
    public static void main(String[] args) {
        pen p1 = new pen();
        p1.color = "blue";
        p1.type = "Ball";

        pen p2 = new pen();
        p2.color = "black";
        p2.type = "Gel";
        // p1.write();
        p1.printclor();
        p2.printclor();

    }
}


