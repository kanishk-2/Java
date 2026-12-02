/*

Q4. Mobile Data Usage-
Problem Statement: You have 10 GB of mobile internet data. 
Every day your usage increases by 0.5 GB: Day 1 uses 1.0 GB, Day 2 uses 1.5 GB, 
Day 3 uses 2.0 GB, Day 4 uses 2.5 GB, and so on. 
Stop when you do not have enough data for the next day.

Question: For how many days can you use the internet?
*/

public class MobileDataUsage {
    public static void main(String[] args) {

        // using while loop
        double data = 10.0;      // Total available internet data in GB
        double usageData = 1.0;  // Data used on Day 1
        int day = 0;             // Number of days internet is used

        // Continue while remaining data is greater than or equal to usageData
        while (data >= usageData) {
            day++;                       // Count this day of internet usage
            data = data - usageData;     // Deduct today's data from total data
            usageData = usageData + 0.5; // Increase next day's usage by 0.5 GB
        }

        System.out.println("Total days internet can be used : "+ day);
    }
}

/*
        // using for loop
        double data = 10.0; // Total available internet data in GB
        int day = 0;        // Number of days internet is used

        // Start usageData at 1.0; run while data >= usageData; increase usageData by 0.5 each day
        for (double usageData = 1.0; data >= usageData; usageData = usageData + 0.5) {
            data = data - usageData; // Deduct today's data usage
            day++;                   // Increment day counter
        }

        System.out.println(day);
*/
