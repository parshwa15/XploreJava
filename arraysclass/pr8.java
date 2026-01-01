//create 2 d array

import java.util.Arrays;

public class pr8 {
    public static void main(String[] args) {
        int [][] arr ={
            {1,2,3},
            {4,5,6},
            {7,8,9},
        };
        
        //printarray
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.println(arr[i][j]);
            }
        }

        //print array
        System.out.println(Arrays.deepToString(arr));
    }
}
