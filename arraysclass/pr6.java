public class pr6 {
    public static void main(String[] args) {
        int[] arr = {76,96,52,41,36,98,58,21};
        int target = 98;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("Element fount at index :"+i);
            }
        }
    }
}
