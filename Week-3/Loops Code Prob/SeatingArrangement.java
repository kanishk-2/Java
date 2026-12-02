/*
Q9. Classroom Seating Arrangement
Problem Statement: A classroom has 40 students sitting in 5 rows (8 seats per row).

Question: Print seat number row by row.
*/

public class SeatingArrangement {
    public static void main(String[] args) {

        // using while loop
        int i = 1; // Row counter (1 to 5)

        while (i <= 5) {
            int j = 1; // Seat counter within row (1 to 8)
            System.out.print("Row " + i + ": ");
            while (j <= 8) {
                int seatNo = (i - 1) * 8 + j; // Calculate seat number (1 to 40)
                System.out.print("Seat " + seatNo + " ");
                j++;
            }
            System.out.println(); // Move to next line after each row
            i++;
        }
    }
}

/*
        // using for loop
        // Outer loop runs for 5 rows
        for (int i = 1; i <= 5; i++) {
            System.out.print("Row " + i + ": ");
            // Inner loop runs for 8 seats in each row
            for (int j = 1; j <= 8; j++) {
                int seatNo = (i - 1) * 8 + j; // Calculate seat number (1 to 40)
                System.out.print("Seat " + seatNo + " ");
            }
            System.out.println(); // New line after each row
        }
*/
