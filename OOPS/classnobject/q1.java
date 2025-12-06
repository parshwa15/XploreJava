//1 Create a class Student with variables name and age. Create one object and print the details.


package OOPS.classnobject;

class Student{
    String name;
    int age;

    void printdetails(){
        System.out.println("The name of  std = "+name);
        System.out.println("The age of Student = "+age);
    }
}

public class q1 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Parshwa";
        s1.age = 20;
        s1.printdetails();

    }
}
