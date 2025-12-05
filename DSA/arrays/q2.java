// Take 5 numbers in an array and print them.

package DSA.arrays;

import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array element are = ");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
