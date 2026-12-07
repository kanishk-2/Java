/*
Example02. Right-Aligned Growing Repeating Digit Triangle (5 to 11111)
Question: How do you print a right-aligned triangle where row i (from 5 down to 1) has (i - 1) leading spaces followed by digit i repeated (N - i + 1) times?
Output:
    5
   44
  333
 2222
11111
Logic: Run outer loop i from N (5) down to 1, print (i - 1) spaces using sp from 1 to i - 1, then print i repeated (N - i + 1) times using j, and move to the next line.
*/

public class Example02 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = N; i >= 1; i--) {
            for (int sp = 1; sp < i; sp++) {
                System.out.print(" ");
            }
            for (int j = i; j <= N; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}

/*
        // using while loop
        int N = 5;
        int i = N;

        while (i >= 1) {
            int sp = 1;
            while (sp < i) {
                System.out.print(" ");
                sp++;
            }

            int j = i;
            while (j <= N) {
                System.out.print(i);
                j++;
            }

            System.out.println();
            i--;
        }
*/
