// add element at begining of array

import java.util.Arrays;

public class q31 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5}; //array given
        int n = arr.length; //for travel in array

        int no = 0; // this is a no add at begining

        int[] newArray = new int[n+1]; // create a new array
        
        newArray[0] = no; //add element at 0th index because we want to add element at begining

        //copy remaining nos in array after adding begining element
        for(int i=0;i<n;i++){
            newArray[i+1] = arr[i]; 
        }


        //printing elment in array 
        System.out.println("after adding new array = ");
        for(int s : newArray){
            System.out.println(s+" ");
        }
        System.out.println(Arrays.toString(newArray));
 


    }
}
