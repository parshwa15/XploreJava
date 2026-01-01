//17 Find the second largest number.
public class q17 {
    public static void main(String[] args) {
        int[] arr = {1, 8, 6, 3, 9, 7, 5, 2, 4};
        int n = arr.length;

        // Bubble Sort (Ascending Order)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // After sorting
        int largest = arr[n - 1];
        int secondLargest = arr[n - 2];

        // Output
        System.out.print("Sorted Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println("Largest Number: " + largest);
        System.out.println("Second Largest Number: " + secondLargest);
    }
}

