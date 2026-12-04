/*
Example07. Triple Nested Star Blocks Grid
Question: How do you print 5 rows where each row has 5 blocks of 5 '*' 
characters separated by two spaces using three nested loops?

Output:
*****  *****  *****  *****  *****  
*****  *****  *****  *****  *****  
*****  *****  *****  *****  *****  
*****  *****  *****  *****  *****  
*****  *****  *****  *****  *****  

Logic: Use outer loop i (1 to 5) for rows, middle loop j (1 to 5) for blocks per row 
with two spaces after each block, and inner loop k (1 to 5) to print 5 stars per block.
*/

public class Example07 {
    public static void main(String[] args) {

        // using for loop
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                for (int k = 1; k <= 5; k++) {
                    System.out.print("*");
                }
                System.out.print("  ");
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int i = 1;

        while (i <= 5) {
            int j = 1;
            while (j <= 5) {
                int k = 1;
                while (k <= 5) {
                    System.out.print("*");
                    k++;
                }
                System.out.print("  ");
                j++;
            }
            System.out.println();
            i++;
        }
*/
