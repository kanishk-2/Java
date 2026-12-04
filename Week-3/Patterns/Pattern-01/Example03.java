/*
Example03. Descending Column Number Grid
Question: How do you print this pattern with i increasing (1 to 5) and j decreasing (5 to 1)?
Output:
15  14  13  12  11
25  24  23  22  21
35  34  33  32  31
45  44  43  42  41
55  54  53  52  51
Logic: Run outer loop i from 1 to 5 and inner loop j backwards from 5 to 1, 
printing i and j together on each step.
*/

public class Example03 {
    public static void main(String[] args) {

        // using for loop
        // Outer loop iterates i from 1 to 5
        for (int i = 1; i <= 5; i++) {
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
        int i = 1; // Row counter from 1 to 5

        while (i <= 5) {
            int j = 5; // Column counter starting from 5 down to 1
            while (j >= 1) {
                System.out.print(i + "" + j + "  "); // Print i followed by descending j
                j--; // Decrement column counter
            }
            System.out.println();
            i++; // Increment row counter
        }
*/
