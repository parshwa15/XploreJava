//32 Check if two arrays are equal.

public class q32 {
    public static void main(String[] args) {
       int[] arr1 = {15, 92, 38, 5, 71};
       int[] arr2 = {15, 92, 38, 5, 71,87,23};
        
       boolean isEqual = true;

       if(arr1.length!=arr2.length){
            isEqual = false;
       }
       else{
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]!=arr2[i]){
                isEqual = false;
                break;
            }
        }
       }
       if(isEqual){
        System.out.println("Arrays are equal");
       }
       else{
        System.out.println("Arrays is not equal");
       }


    }
}
