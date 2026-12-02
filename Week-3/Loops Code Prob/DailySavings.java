/*
Q3. Daily Savings Target
Problem Statement: You want to save ₹1000. 
On day 1 you save ₹10, on day 2 you save ₹20, on day 3 you save ₹30, 
and each day you save ₹10 more than the previous day. 
Continue until your total savings reaches or crosses ₹1000.

Question: How many days do you need?
*/

public class DailySavings {
    public static void main(String[] args) {

        // using while loop
        int save = 0;      // Total savings accumulated
        int day = 10;      // Savings amount for the current day
        int totalDays = 0; // Counter for number of days

        // Continue saving until total savings reaches or crosses 1000
        while (save < 1000) {
            save = save + day; // Add today's saving to total
            day = day + 10;    // Increase next day's saving by 10
            totalDays++;       // Increment day counter
        }

        System.out.println("Days needed: " + totalDays);
        System.out.println("Total saved: " + save);
    }
}

/*
        // using for loop
        int save = 0;      // Total savings accumulated
        int totalDays = 0; // Counter for number of days

        // Start day saving at 10; run while save < 1000; increase day saving by 10
        for (int day = 10; save < 1000; day = day + 10) {
            save = save + day; // Add today's saving to total
            totalDays++;       // Increment day counter
        }

        System.out.println("Days needed: " + totalDays);
        System.out.println("Total saved: " + save);
*/
