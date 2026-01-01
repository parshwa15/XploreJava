import java.util.Scanner;

public class q26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total marks out of 500:");
        float marks = sc.nextFloat();

        if (marks < 0 || marks > 500) {
            System.out.println("Invalid marks entered!");
        } else {
            float percentage = (marks / 500) * 100;
            System.out.println("You got " + percentage + "%");

            if (percentage >= 80) {
                System.out.println("Grade: A+");
            } else if (percentage >= 60) {
                System.out.println("Grade: B+");
            } else if (percentage >= 40) {
                System.out.println("Grade: C+");
            } else {
                System.out.println("Grade: Fail");
            }
        }

        sc.close();
    }
}
