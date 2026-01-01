
import java.util.Arrays;
import java.util.Scanner;

//10 Search a given number and print its index

public class q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array = ");
        int size = sc.nextInt();

        System.out.println("Enter array elements=");
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Your array = ");
        System.out.println(Arrays.toString(arr));

        System.out.println("Enter target to find index of that target = ");
        int target = sc.nextInt();
        boolean found = false;

        //for find target 
        for(int i=0;i<size;i++){
            if(arr[i]==target){
                System.out.println("Your target found at index "+i);
                found=true;
            }

        }
        if(!found){
            System.out.println("Target not found");
        }
        sc.close();
    }
}
