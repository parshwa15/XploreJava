// 12 Write a Java program to reverse an array in place.
// Input: arr = [1, 2, 3, 4, 5]
// Output: [5, 4, 3, 2, 1]
// // Hint: Use a loop to swap elements from start and end.

import java.util.Arrays;

public class q12 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        
        int start =0;
        int end = arr.length-1;
        System.out.println("Original array =");
        System.out.println(Arrays.toString(arr));
        while(start<end){
            int temp =arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        System.out.println("Reverse array =");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        
    }
}
