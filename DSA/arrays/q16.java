// 16 Replace all odd numbers with -1.

import java.util.Arrays;

public class q16 {
    public static void main(String[] args) {
        int[] arr = {1,5,2,3,6,4,8,9,7,5};
        int n = arr.length;

        for(int i=0;i<n;i++){
            if(arr[i]%2!=0){
                arr[i] = -1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
