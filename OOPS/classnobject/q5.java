//5 Create a class Person with a method sayHello() that prints “Hello”.

package OOPS.classnobject;

class Person{
    String name;

    void sayHello(){
        System.out.println("Hello "+name);
    }
}

public class q5 {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.name = "Parshwa";
        p1.sayHello();
    }
}
