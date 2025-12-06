//Find the average of array elements.

package DSA.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter size of array :");
        int size = sc.nextInt();

        // accept elements
        System.out.println("Enter elements of array = ");
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }

        //to print array
        System.out.println(Arrays.toString(arr));

        // calculate avg of array
        // int count=0;
        // for(int i=0;i<size;i++){
        //     count++;
        // }


        int sum=0;
        for(int i=0;i<size;i++){
            sum = sum +arr[i];
        }

        int avg = sum/arr.length;
        System.out.println("The average is ="+avg);

    }
}
