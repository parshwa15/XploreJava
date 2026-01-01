//29 Find the difference between max and min element.

public class q29 {
    public static void main(String[] args) {
        int[] arr = {12,45,34,7,54,35,76,87,89};
        int max=arr[0];
        int n = arr.length;

        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println(max);

        int min = arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println(min);

        int diff = max - min;
        System.out.println("Difference between max and min = "+diff);
    }
}
