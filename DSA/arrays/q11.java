// 11 Count how many times a number appears in the array.

public class q11 {
    public static void main(String[] args) {
        int[] arr= {10,50,36,42,10,36,96,45};
        int no=10;
        int count=0;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]==no){
                count++;
            }
        }
        System.out.println("The no will apper "+count);
    }
}
