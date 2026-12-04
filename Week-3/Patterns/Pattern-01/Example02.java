/*
Example02. Ascending Row-Column Number Grid
Question: How do you print this ascending row-column number pattern using i and j?
Output:
11  12  13  14  15
21  22  23  24  25
31  32  33  34  35
41  42  43  44  45
51  52  53  54  55

Logic: Use an outer loop i from 1 to 5 for rows and 
an inner loop j from 1 to 5 for columns, printing i followed by j in each cell.

*/

public class Example02 {
    public static void main(String[] args) {

        // using for loop
        // Outer loop iterates i from 1 to 5
        for (int i = 1; i <= 5; i++) {
            // Inner loop iterates j from 1 to 5
            for (int j = 1; j <= 5; j++) {
                System.out.print(i + "" + j + "  ");
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int i = 1; // Row counter starting from 1 to 5

        while (i <= 5) {
            int j = 1; // Column counter starting from 1 to 5
            while (j <= 5) {
                System.out.print(i + "" + j + "  "); // Concatenate i and j as two-digit code
                j++; // Increment column counter
            }
            System.out.println();
            i++; // Increment row counter
        }
*/
