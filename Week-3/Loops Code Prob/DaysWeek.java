/*
Q11. Weeks and Days in a 31-Day Month
Problem Statement: You have 31 days in a month, grouped into weeks with day counts (cnt) up to 7.

Question: How do you print weekNo and day for 31 days?
*/

public class DaysWeek {
    public static void main(String[] args) {

        // using while loop
        int day = 1;    // Overall day counter (1 to 31)
        int weekNo = 1; // Week number counter

        // Continue while day is within 31
        while (day <= 31) {
            int cnt = 1; // Day counter within the current week (1 to 7)
            while (cnt <= 7 && day <= 31) {
                System.out.println("weekNo: " + weekNo + ", cnt: " + cnt + ", day: " + day); // Print weekNo, cnt, and day
                cnt++; // Increment week day count
                day++; // Increment overall day
            }
            weekNo++; // Increment weekNo for next week
        }
    }
}

/*
        // using for loop
        int weekNo = 1; // Week number counter

        // Outer loop tracks day from 1 to 31 and increments weekNo after each week
        for (int day = 1; day <= 31; weekNo++) {
            // Inner loop tracks cnt up to 7 while day <= 31
            for (int cnt = 1; cnt <= 7 && day <= 31; cnt++, day++) {
                System.out.println("weekNo: " + weekNo + ", cnt: " + cnt + ", day: " + day); // Print weekNo, cnt, and day
            }
        }
*/
