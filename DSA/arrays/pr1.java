package DSA.arrays;

import java.util.Scanner;

public class pr1 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        ///take a size as input 
        System.out.print("Enter size of array : ");
        int size  = sc.nextInt();
        int [] nos = new int[size];

        //take elemets of array from user  input
        System.out.println("Enter elements in array");
        for(int i=0;i<size;i++){
            nos[i] = sc.nextInt();
        }

        // //print ellements from array
        // System.out.println("Array elements are =");

        // for(int i=0;i<size;i++){
        //     System.out.println(nos[i]);
        // }




        // int[] marks = new int[4];
        // marks[0] = 90;
        // marks[1] = 70;
        // marks[2] = 80;
        // marks[3] = 78;
        // // System.out.println(marks[0]);
        // // System.out.println(marks[1]);
        // // System.out.println(marks[2]);

        // for(int i=0;i<marks.length;i++){
        //     System.out.println(marks[i]);
        // }


        // int [] nos = {10,20,30,40,50};
        // for(int i = 0; i<nos.length;i++){
        //     System.out.println(nos[i]);
        // }

        

    }
}
