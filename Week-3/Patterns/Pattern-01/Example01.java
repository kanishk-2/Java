/*
Example01. 5x5 Star Grid Pattern
Question: How do you print 5 rows of 5 '*' characters each?
Output:
*****
*****
*****
*****
*****
Logic: Use an outer loop to control the 5 rows and 
an inner loop to print 5 '*' characters in each row, 
starting a new line after each row.
*/

public class Example01 {
    public static void main(String[] args) {

        // using for loop
        // Outer loop runs for 5 rows (i from 1 to 5)
        for (int i = 1; i <= 5; i++) {
            // Inner loop prints '*' 5 times in each row (j from 1 to 5)
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int i = 1; // Outer loop counter for rows (1 to 5)

        while (i <= 5) {
            int j = 1; // Inner loop counter for columns (1 to 5)
            while (j <= 5) {
                System.out.print("*"); // Print '*' in the current row
                j++; // Move to next column
            }
            System.out.println();
            i++; // Move to next row
        }
*/
