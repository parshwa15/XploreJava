// Count how many even numbers are in the array.

import java.util.Arrays;
import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        //take length of array
        System.out.println("Enter the length");
        int size = sc.nextInt();

        //take elements in array
        System.out.println("Enter element to add in array=");
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        //print array
        // System.out.println("The array is =");
        // for(int i=0;i<size;i++){
        //     System.out.println(arr[i]);
        // }
        System.out.println(Arrays.toString(arr));


        int count=0;
        for(int i=0;i<size;i++){
            if(arr[i]%2==0){
                count = count+1;
            }
        }
        System.out.println("The count of even no is ="+count);

    }
}
