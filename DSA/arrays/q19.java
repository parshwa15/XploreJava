//19 Print all elements at even indices.

public class q19 {
    public static void main(String[] args) {
        int[] arr={10,28,36,97,6,43,42,693,724,12,63};
        int n = arr.length;

        for(int i=0;i<n;i++){
            if(i%2==0){
                System.out.println(arr[i]);
            }
        }
    }
}
