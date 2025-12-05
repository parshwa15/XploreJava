// Take an array input and print it in reverse order.
//{1,2,3,4,5,6} -> {6,5,4,3,2,1}
package DSA.arrays;

import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //take size of array as input
        System.out.println("Enter size of array=");
        int size = sc.nextInt();

        //take array elements from user 
        System.out.println("Enter elements to store in array =");
        int[] arr= new int[size];
        int n=arr.length;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        //print the array
        System.out.println("The array elements are =");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        //print reverse array
        System.out.println("The reverse array is =");
        for(int i=n-1;i>=0;i--){
            System.out.println(arr[i]);
        }

    }
}
