// Find the sum of all elements of the array.
package DSA.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10,64,28,36,50};
        int n = arr.length;
        //print the given array
        // for(int i=0;i<n;i++){
        //     System.out.println(arr[i]);

        // }
        System.out.println(Arrays.toString(arr)); //to print array
        
        //calculate sum of array 
        int sum=0;

        for(int i=0;i<n;i++){
            sum = sum+arr[i];
        }

        System.out.println("The sum of array = "+sum);
    }
}
