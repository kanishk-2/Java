/*
Q6. Chanting Rounds
Problem Statement: You do 3 rounds (time from 1 to 3) of chanting. In each round, you chant "mantra 1" 108 times and "mantra 2" 108 times.

Question: How can you print "mantra 1" and "mantra 2" across all 3 rounds?
*/

public class Chanting {
    public static void main(String[] args) {

        // using while loop
        int time = 1; // Outer loop counter for rounds (1 to 3)

        while (time <= 3) {
            int x = 1; // Counter for mantra 1
            while (x <= 108) {
                System.out.println("Round " + time + " - mantra 1 (" + x + ")"); // Print mantra 1 with round and count
                x++; // Increment mantra 1 counter
            }

            int y = 1; // Counter for mantra 2
            while (y <= 108) {
                System.out.println("Round " + time + " - mantra 2 (" + y + ")"); // Print mantra 2 with round and count
                y++; // Increment mantra 2 counter
            }

            time++; // Move to the next round
        }
    }
}

/*
        // using for loop
        // Outer loop runs for 3 rounds (time from 1 to 3)
        for (int time = 1; time <= 3; time++) {
            // Inner loop 1 prints "mantra 1" 108 times
            for (int x = 1; x <= 108; x++) {
                System.out.println("Round " + time + " - mantra 1 (" + x + ")");
            }

            // Inner loop 2 prints "mantra 2" 108 times
            for (int y = 1; y <= 108; y++) {
                System.out.println("Round " + time + " - mantra 2 (" + y + ")");
            }
        }
*/
