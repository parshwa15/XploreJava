// 21 Swap first and last elements of array.

public class q21 {
    public static void main(String[] args) {
        int[] arr = {10,86,36,9,7,52,32,41,56};
        int n = arr.length;
        int first=arr[0];
        int last = arr[n-1];
        
        int temp = first;
        first = last;
        last = temp;

        System.out.println("After swapping:");
        for(int no:arr){
            System.out.println(no+"");
        }
        
    }
}
