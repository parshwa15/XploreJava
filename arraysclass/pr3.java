// sum of array

public class pr3 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,0};
        int n = arr.length;
        int sum=0;

        //calculation of sum of all elements of array

        for(int i=0;i<n;i++){
            sum = sum+arr[i];
        }
        System.out.println("The sum of array = "+sum);
    }
}
