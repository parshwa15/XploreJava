// 8 Find the largest number in the array.



public class q8 {
    public static void main(String[] args) {
        int[] arr = {10,86,30,42,2,46,36};
        int n = arr.length;
        int max=arr[0];
        
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("Largest no ="+max);
    }
}
