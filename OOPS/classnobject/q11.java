package OOPS.classnobject;
class Std{
    int rno;
    String name;
    int marks;

    Std(int rno,String name,int marks){
        this.rno = rno;
        this.name = name;
        this.marks = marks;
    }

    void printInfo(){
        System.out.println("The roll no = "+rno);
        System.out.println("The name = "+name);
        System.out.println("The marks = "+marks);
    }
}
public class q11 {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        Std s1 = new Std(101,"Parshwa",85);
        s1.printInfo();
    }
}
