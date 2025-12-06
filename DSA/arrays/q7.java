//Count how many odd numbers are in the array.

import java.util.Arrays;

public class q7 {
    public static void main(String[] args) {
        int[] arr={10,85,63,49,14,36};
        int count = 0;
        int n = arr.length;

        //print given array
        System.out.println(Arrays.toString(arr));

        for(int i=0;i<n;i++){
            if(arr[i]%2!=0){
                count = count+1;
            }
        }
        System.out.println("The count of odd no is = "+count);
    }
}
