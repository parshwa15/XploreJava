
import java.util.Scanner;

public class pr7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array = ");
        int size = sc.nextInt();

        System.out.println("Enter array elements = ");
        int[] nos = new int[size];
        for(int i=0;i<size;i++){
            nos[i]=sc.nextInt();
        } 

        System.out.println("Your array is = ");
        for(int i=0;i<size;i++){
            System.out.println(nos[i]);
        }

        System.out.println("Enter target for finding in array = ");
        int target = sc.nextInt();

        boolean found = false;

        for(int i=0;i<size;i++){
            if(nos[i]==target){
                System.out.println("Element found at index ="+i);
                found = true;
                break;
            }
        }
                    if(!found){
                System.out.println("Element not found");
            }
        sc.close();
    }
}
