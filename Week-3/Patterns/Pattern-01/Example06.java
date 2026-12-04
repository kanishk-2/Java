/*
Example06. Five Side-by-Side 5x5 Star Blocks
Question: How do you print 5 side-by-side 5x5 star blocks across 5 rows?

Output:
*****  *****  *****  *****  *****
*****  *****  *****  *****  *****
*****  *****  *****  *****  *****
*****  *****  *****  *****  *****
*****  *****  *****  *****  *****

Logic: Use an outer loop for 5 rows, a middle loop for 5 blocks per row 
separated by two spaces, and an inner loop to print 5 stars per block.
*/

public class Example06 {
    public static void main(String[] args) {

        // using for loop
        // Outer loop runs for 5 rows (i from 1 to 5)
        for (int i = 1; i <= 5; i++) {
            // Loop for 5 blocks across the row
            for (int block = 1; block <= 5; block++) {
                // Inner loop prints 5 '*' characters for each block
                for (int j = 1; j <= 5; j++) {
                    System.out.print("*");
                }
                // Add spacing between blocks
                if (block < 5) {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int i = 1; // Outer loop counter for rows (1 to 5)

        while (i <= 5) {
            int block = 1; // Counter for the 5 side-by-side blocks in a row
            while (block <= 5) {
                int j = 1; // Counter for 5 '*' characters in one block
                while (j <= 5) {
                    System.out.print("*"); // Print one star
                    j++;
                }
                if (block < 5) {
                    System.out.print("  "); // Print two spaces between blocks
                }
                block++;
            }
            System.out.println();
            i++;
        }
*/
