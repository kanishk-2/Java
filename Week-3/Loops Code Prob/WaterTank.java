/*
Q7. Filling a Water Tank
Problem Statement: Every hour, water is added to a tank: 1st hr -> 100 litre, 2nd hr -> 150 litre, 3rd hr -> 200 litre, 4th hr -> 250 litre, and 50 litre more each hour. Stop when the tank becomes full (1000 litre capacity).

Question: After how many hr will the tank become full?
*/

public class WaterTank {
    public static void main(String[] args) {

        // using while loop
        int capacity = 1000; // Tank capacity in litres
        int water = 0;       // Current water in tank
        int litre = 100;     // Water added in 1st hr
        int hr = 0;          // Hour counter

        // Keep adding water until tank reaches or exceeds capacity
        while (water < capacity) {
            hr++;                  // Increment hour
            water = water + litre; // Add water for current hour
            litre = litre + 50;    // Increase water added in next hour by 50
        }

        System.out.println("Tank will be full after " + hr + " hr with " + water + " litres of water.");
    }
}

/*
        // using for loop
        int capacity = 1000; // Tank capacity in litres
        int water = 0;       // Current water in tank
        int hr = 0;          // Hour counter

        // Start litre at 100; run while water < capacity; increase litre by 50 each hour
        for (int litre = 100; water < capacity; litre = litre + 50) {
            hr++;                  // Increment hour
            water = water + litre; // Add water for current hour
        }

        System.out.println("Tank will be full after " + hr + " hr with " + water + " litres of water.");
*/
