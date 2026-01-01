//15 Replace all negative numbers with 0.

import java.util.Arrays;

public class q15 {
    public static void main(String[] args) {
        int[] arr = {1,-8,6,5,9,-6,7,-3,4,-2};
        int n = arr.length;

        for(int i=0;i<n;i++){
            if(arr[i]<0){
                arr[i]=0;
            }
        }
        System.out.println(Arrays.toString(arr));

        // updated array 
        // System.out.println("Updated array");
        // for(int i=0;i<n;i++){
            
        // }
    }   
}
