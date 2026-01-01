// 26 Print only prime numbers from the array
public class q26 {
    public static void main(String[] args) {

        int[] arr = {10, 24, 54, 54, 34, 75, 77, 85, 34, 67};

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int count = 0;

            for (int j = 1; j <= num; j++) {
                if (num % j == 0) {
                    count++;
                }
            }

            if (count == 2) {   // prime condition
                System.out.println(num);
            }
        }
    }
}
