//20 Print all elements at odd indices.

public class q20 {
    public static void main(String[] args) {
        int[] arr = {10,86,42,36,94,1,7,56,32,20};
        int n = arr.length;

        for(int i=0;i<n;i++){
            if(i%2!=0){
                System.out.println(arr[i]);
            }
        }
    }
}
