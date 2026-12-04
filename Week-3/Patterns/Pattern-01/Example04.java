/*
Example04. Reverse Row and Column Number Grid
Question: How do you print this pattern with both i and j decreasing from 5 down to 1?

Output:
55  54  53  52  51
45  44  43  42  41
35  34  33  32  31
25  24  23  22  21
15  14  13  12  11

Logic: Decrement both outer loop i and inner loop j from 5 down to 1, 
printing i and j side by side in each position.

*/

public class Example04 {
    public static void main(String[] args) {

        // using for loop
        // Outer loop iterates i from 5 down to 1
        for (int i = 5; i >= 1; i--) {
            // Inner loop iterates j from 5 down to 1
            for (int j = 5; j >= 1; j--) {
                System.out.print(i + "" + j + "  ");
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int i = 5; // Row counter starting at 5 down to 1

        while (i >= 1) {
            int j = 5; // Column counter starting at 5 down to 1
            while (j >= 1) {
                System.out.print(i + "" + j + "  "); // Print descending i and descending j
                j--; // Decrement column counter
            }
            System.out.println();
            i--; // Decrement row counter
        }
*/
