//Print only positive numbers from the array.

public class q14 {
    public static void main(String[] args) {
        int [] arr= {1,8,9,-3,2,4,-7,4,3,6,3,2,-8,-14,-45};
        int n = arr.length;

        for(int i=0;i<n;i++){
            if(arr[i]>0){
                System.out.println("Positive nos in array = "+arr[i]);
            }
        }
    }
}
