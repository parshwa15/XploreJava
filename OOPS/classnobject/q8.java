package OOPS.classnobject;

// 8 Create a class to store employee data: empName, empId. Print them.

import java.util.Scanner;


class Employee{
    int empId;
    String empName;

    void printDetails(){
        System.out.println("The ID of Employee = "+empId);
        System.out.println("The name of Employee = "+empName);
    }
}
public class q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee e1= new Employee();
        System.out.println("Enter Employee Id = ");
        e1.empId = sc.nextInt();

        System.out.println("Enter  Employee name = ");
        e1.empName = sc.nextLine();

        e1.printDetails();
    }
}
