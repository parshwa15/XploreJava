//7 Make a class Dog with method bark(). Create multiple objects.

package OOPS.classnobject;

class Dog{
    String name;

    void bark(){
        System.out.println(name+" is barking");
    }
}
public class q7 {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.name = "Mydog";
        d1.bark();

        Dog d2 = new Dog();
        d2.name = "NewDog";
        d2.bark();
    }
}
