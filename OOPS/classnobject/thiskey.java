package OOPS.classnobject;

//this keyword used 

class Student{
    String name;
    int age;

    void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
}
public class thiskey {
    public static void main(String[] args) {
        Student s1 =  new Student();
        s1.name = "Parshwa";
        s1.age = 18;
        s1.printInfo();
    }
}
