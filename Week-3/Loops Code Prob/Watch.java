/*
Q10. Clock: Hours, Minutes, and Seconds
Problem Statement: Calculate and display hours, minutes, and seconds using nested loops.

Question: How do you iterate through hr, min, and sec?
*/

public class Watch {
    public static void main(String[] args) {

        // using while loop
        int hr = 0; // Hours counter

        while (hr < 24) {
            int min = 0; // Minutes counter
            while (min < 60) {
                int sec = 0; // Seconds counter
                while (sec < 60) {
                    System.out.println("Time - hr: " + hr + ", min: " + min + ", sec: " + sec); // Print hr, min, sec
                    sec++; // Increment seconds
                }
                min++; // Increment minutes
            }
            hr++; // Increment hours
        }
    }
}

/*
        // using for loop
        // Outer loop for hours (0 to 23)
        for (int hr = 0; hr < 24; hr++) {
            // Middle loop for minutes (0 to 59)
            for (int min = 0; min < 60; min++) {
                // Inner loop for seconds (0 to 59)
                for (int sec = 0; sec < 60; sec++) {
                    System.out.println("Time - hr: " + hr + ", min: " + min + ", sec: " + sec); // Print hr, min, sec
                }
            }
        }
*/
