//33 Merge two arrays into a third array.

public class q33 {
    public static void main(String[] args) {
        int[] arr = {15, 92, 38, 5, 71};
        int[] arr2 = {23,56,43,57,89,32};

        int[] newarray = new int[arr.length+arr2.length];
        int idx = 0;

        for(int i=0;i<arr.length;i++){
            arr[i] = newarray[idx];
            idx++;
        }

        

    }
}
