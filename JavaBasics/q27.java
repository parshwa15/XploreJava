//q27 Take a time in 24-hr format (HH MM) and convert it into 12-hour format (AM/PM).

import java.util.Scanner;

public class q27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour (0-23): ");
        int hour = sc.nextInt();

        System.out.print("Enter minutes (0-59): ");
        int minute = sc.nextInt();

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid time entered!");
        } else {
            String period;
            int displayHour;

            if (hour == 0) {
                displayHour = 12;
                period = "AM";
            } else if (hour < 12) {
                displayHour = hour;
                period = "AM";
            } else if (hour == 12) {
                displayHour = 12;
                period = "PM";
            } else {
                displayHour = hour - 12;
                period = "PM";
            }

            System.out.printf("12-hour format: %02d:%02d %s", displayHour, minute, period);
        }

        sc.close();
    }
}

/*
Q27: Convert 24-hour time format (HH MM) into 12-hour format (AM/PM)

Explanation:

1. We use the Scanner class to take hour and minute input from the user.
   - Hour should be between 0 and 23.
   - Minute should be between 0 and 59.

2. First, we validate the input.
   - If the hour or minute is outside the valid range,
     the program prints "Invalid time entered".

3. If the input is valid, we convert 24-hour time to 12-hour format.

4. Conversion Logic:
   - If hour == 0:
     → It is midnight.
     → Display hour as 12 and period as AM.
     → Example: 00:15 → 12:15 AM

   - If hour is between 1 and 11:
     → Time is in the morning.
     → Display hour remains the same and period is AM.
     → Example: 09:30 → 09:30 AM

   - If hour == 12:
     → It is noon.
     → Display hour as 12 and period as PM.
     → Example: 12:00 → 12:00 PM

   - If hour is between 13 and 23:
     → Time is in the evening or night.
     → Subtract 12 from hour and set period as PM.
     → Example: 18:45 → 06:45 PM

5. Finally, the converted time is printed in HH:MM AM/PM format.
   - %02d is used to always display two digits for hour and minute.

6. The Scanner object is closed at the end to free system resources.
*/
