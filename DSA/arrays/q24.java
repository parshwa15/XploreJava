//24 Count how many numbers are divisible by 3.

public class q24 {
    public static void main(String[] args) {
        int [] arr = {2,3,5,6,22,4,57,67,53,5,3,2534,89};
        int n = arr.length;
        int count = 0;

        for(int i=0;i<n;i++){
            if(arr[i]%3==0){
                count++;
            }
        }
        System.out.println("No divisible by 3 is = "+count);
    }
}
