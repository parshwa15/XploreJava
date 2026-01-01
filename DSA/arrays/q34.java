//34 add element at end of array list

import java.util.Arrays;

public class q34 {
    public static void main(String[] args) {
        int[] arr = {10,34,667,433,77,45};
        //find array length
        int n = arr.length; 
        
        
        int no = 346;

        //create new array
        int[] newarray = new int[arr.length+1];

        //copy element in new array
        for(int i=0;i<n;i++){
            newarray[i]=arr[i];
        }
        newarray[n] = no;

        System.out.println(Arrays.toString(newarray));

      
    }
}
