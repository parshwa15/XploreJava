//25 Count numbers divisible by both 3 and 5.
public class q25 {
    public static void main(String[] args) {
        int [] arr = {2,3,5,6,22,4,57,67,53,5,3,2534,89};
        int n = arr.length;
        int count = 0;

        for(int i=0;i<n;i++){
            if(arr[i]%3==0 && arr[i]%5 == 0 ){
                count++;
            }
        }
        System.out.println("No divisible by 3&5 is = "+count);
    }
}
