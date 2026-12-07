/*
Example06. Right-Shifted Shrinking Ascending Triangle Ending at N (12345 to 5)
Question: How do you print rows with i from 1 to N (5), adding (i - 1) leading spaces and counting up from i to N (5)?
Output:
12345
 2345
  345
   45
    5
Logic: Run outer loop i from 1 to N (5), print (i - 1) leading spaces using sp from 1 to i - 1, print j from i up to N, and move to the next line.
*/

public class Example06 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = 1; i <= N; i++) {
            for (int sp = 1; sp < i; sp++) {
                System.out.print(" ");
            }
            for (int j = i; j <= N; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = 1;

        while (i <= N) {
            int sp = 1;
            while (sp < i) {
                System.out.print(" ");
                sp++;
            }

            int j = i;
            while (j <= N) {
                System.out.print(j);
                j++;
            }

            System.out.println();
            i++;
        }
*/
