/*
Example05. Descending Row with Ascending Column Grid
Question: How do you print this pattern with i decreasing (5 to 1) and j increasing (1 to 5)?

Output:
51  52  53  54  55
41  42  43  44  45
31  32  33  34  35
21  22  23  24  25
11  12  13  14  15

Logic: Decrement outer loop i from 5 down to 1 for each row while 
incrementing inner loop j from 1 to 5 across columns.
*/

public class Example05 {
    public static void main(String[] args) {

        // using for loop
        // Outer loop iterates i from 5 down to 1
        for (int i = 5; i >= 1; i--) {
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
        int i = 5; // Row counter starting from 5 down to 1

        while (i >= 1) {
            int j = 1; // Column counter starting from 1 to 5
            while (j <= 5) {
                System.out.print(i + "" + j + "  "); // Print descending i and ascending j
                j++; // Increment column counter
            }
            System.out.println();
            i--; // Decrement row counter
        }
*/
