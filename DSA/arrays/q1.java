// 1 take an array as input from user search for a given no x and print the index of that no
package DSA.arrays;

import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        //take  array size
        System.out.println("Enter the size of  the array");
        int size = sc.nextInt();
        
        //take  elements from user 
        int[] nos = new int[size];
        System.out.println("Enter the elements in array");
        for(int i=0;i<size;i++){
            nos[i] = sc.nextInt();
        }

        //take target element as input
        System.out.println("enter target element = ");
        int target = sc.nextInt();

        for(int i=0;i<nos.length;i++){
            if(nos[i]==target){
                System.out.println("Element found at index :"+i);
            }
            else{
                System.out.println("Element not found");
            }

        }
        sc.close();
    }
}
