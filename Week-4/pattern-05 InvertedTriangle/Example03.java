/*
Example03. Right-Shifted Shrinking Ascending Triangle (12345 to 1)
Question: How do you print rows with i from N (5) down to 1, adding (N - i) leading spaces and printing numbers from 1 up to i?
Output:
12345
 1234
  123
   12
    1
Logic: Run outer loop i from N (5) down to 1, print (N - i) leading spaces using sp from i to N - 1, print numbers 1 to i using j, and move to the next line.
*/

public class Example03 {
    public static void main(String[] args) {

        // using for loop
        int N = 5;
        for (int i = N; i >= 1; i--) {
            for (int sp = i; sp < N; sp++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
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
            int sp = i;
            while (sp < N) {
                System.out.print(" ");
                sp++;
            }

            int j = 1;
            while (j <= i) {
                System.out.print(j);
                j++;
            }

            System.out.println();
            i--;
        }
*/
