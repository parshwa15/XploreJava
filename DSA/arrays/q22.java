public class q22 {
    public static void main(String[] args) {
        int[] arr = {10,293,47348,74,68,4,57,6,9,0};
        int[] arr2 = new int[arr.length];

        for(int i=0;i<arr.length;i++){
            arr[2] = arr[i];
        }

        System.out.println("Elements of copied array:");
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }
    }
}

