//23 Check if the array is sorted (ascending).

public class q23 {
    public static void main(String[] args) {
        int[] arr = {2,3,1,4,5,6,8,7};
        int n = arr.length;
        boolean issorted= true;

        for(int i=0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                issorted = false;
                break;
            }
        }
        if(issorted){
            System.out.println("array is sorted");
        }
        else{
            System.out.println("array is not sorted");
        }
    }
}
