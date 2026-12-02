/*
Q8. Pocket Money Saved Over 30 Days
Problem Statement: A person saves ₹10 on 1st day, ₹20 on 2nd day, ₹30 on 3rd day, and ₹10 more each day.

Question: How much money will the person save after 30 days?
*/

public class PocketMoney {
    public static void main(String[] args) {

        // using while loop
        int day = 1;         // Day counter starting at 1
        int amt = 10;        // Amount saved on 1st day
        int pocketMoney = 0; // Total pocket money saved

        // Loop from day 1 through day 30
        while (day <= 30) {
            pocketMoney = pocketMoney + amt; // Add today's savings to pocketMoney
            day++;                           // Move to next day
            amt = amt + 10;                  // Increase next day's amount by 10
        }

        System.out.println("Total pocket money saved after " + (day - 1) + " days: " + pocketMoney);
    }
}

/*
        // using for loop
        int amt = 10;        // Amount saved on 1st day
        int pocketMoney = 0; // Total pocket money saved
        int day = 1;         // Day counter

        // Loop for 30 days
        for (; day <= 30; day++) {
            pocketMoney = pocketMoney + amt; // Add today's savings to pocketMoney
            amt = amt + 10;                  // Increase next day's amount by 10
        }

        System.out.println("Total pocket money saved after " + (day - 1) + " days: " + pocketMoney);
*/
