public class q9 {
    public static void main(String[] args) {
        int[] arr = {10,3,6,78,69,21,56};
        int n = arr.length;
        int min = arr[0];

        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println("Small no = "+min);

    }
}
